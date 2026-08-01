package com.luxurystay.hotel.service.impl;

import com.luxurystay.hotel.dto.BookingDTO;
import com.luxurystay.hotel.dto.BookingRequestDTO;
import com.luxurystay.hotel.entity.*;
import com.luxurystay.hotel.exception.BadRequestException;
import com.luxurystay.hotel.exception.ResourceNotFoundException;
import com.luxurystay.hotel.repository.*;
import com.luxurystay.hotel.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class BookingServiceImpl implements BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoomRepository roomRepository;

    @Autowired
    private CouponRepository couponRepository;

    @Autowired
    private PaymentRepository paymentRepository;

    @Override
    @Transactional
    public BookingDTO createBooking(UUID userId, BookingRequestDTO requestDTO) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));

        Room room = roomRepository.findById(requestDTO.getRoomId())
                .orElseThrow(() -> new ResourceNotFoundException("Room not found with id: " + requestDTO.getRoomId()));

        if (requestDTO.getCheckOutDate().isBefore(requestDTO.getCheckInDate()) ||
                requestDTO.getCheckOutDate().isEqual(requestDTO.getCheckInDate())) {
            throw new BadRequestException("Check-out date must be after check-in date");
        }

        long nights = ChronoUnit.DAYS.between(requestDTO.getCheckInDate(), requestDTO.getCheckOutDate());
        if (nights <= 0) nights = 1;

        BigDecimal pricePerNight = room.getPricePerNight();
        BigDecimal totalAmount = pricePerNight.multiply(BigDecimal.valueOf(nights));
        BigDecimal discountAmount = BigDecimal.ZERO;

        Coupon coupon = null;
        if (requestDTO.getCouponCode() != null && !requestDTO.getCouponCode().trim().isEmpty()) {
            coupon = couponRepository.findByCode(requestDTO.getCouponCode().trim().toUpperCase())
                    .orElse(null);
            if (coupon != null && Boolean.TRUE.equals(coupon.getActive())) {
                if (coupon.getDiscountType() == DiscountType.PERCENTAGE) {
                    discountAmount = totalAmount.multiply(coupon.getDiscountValue()).divide(BigDecimal.valueOf(100));
                    if (coupon.getMaxDiscountAmount() != null && discountAmount.compareTo(coupon.getMaxDiscountAmount()) > 0) {
                        discountAmount = coupon.getMaxDiscountAmount();
                    }
                } else if (coupon.getDiscountType() == DiscountType.FIXED_AMOUNT) {
                    discountAmount = coupon.getDiscountValue();
                }
            }
        }

        BigDecimal finalAmount = totalAmount.subtract(discountAmount);
        if (finalAmount.compareTo(BigDecimal.ZERO) < 0) {
            finalAmount = BigDecimal.ZERO;
        }

        Booking booking = new Booking();
        booking.setBookingReference("LUX-" + System.currentTimeMillis() % 1000000);
        booking.setUser(user);
        booking.setRoom(room);
        booking.setCheckInDate(requestDTO.getCheckInDate());
        booking.setCheckOutDate(requestDTO.getCheckOutDate());
        booking.setNumGuests(requestDTO.getGuests() != null ? requestDTO.getGuests() : 1);
        booking.setNumNights((int) nights);
        booking.setTotalAmount(totalAmount);
        booking.setDiscountAmount(discountAmount);
        booking.setFinalAmount(finalAmount);
        booking.setCoupon(coupon);
        booking.setSpecialRequests(requestDTO.getSpecialRequests());
        booking.setStatus(BookingStatus.PENDING);

        Booking saved = bookingRepository.save(booking);

        return mapToDTO(saved);
    }

    @Override
    public BookingDTO getBookingById(UUID id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found with id: " + id));
        return mapToDTO(booking);
    }

    @Override
    public BookingDTO getBookingByReference(String reference) {
        Booking booking = bookingRepository.findByBookingReference(reference)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found with reference: " + reference));
        return mapToDTO(booking);
    }

    @Override
    public List<BookingDTO> getUserBookings(UUID userId) {
        return bookingRepository.findByUserId(userId).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<BookingDTO> getAllBookings() {
        return bookingRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public BookingDTO updateBookingStatus(UUID id, String status) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found with id: " + id));

        booking.setStatus(BookingStatus.valueOf(status.toUpperCase()));
        return mapToDTO(bookingRepository.save(booking));
    }

    @Override
    @Transactional
    public BookingDTO cancelBooking(UUID id, UUID userId) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found with id: " + id));

        if (!booking.getUser().getId().equals(userId)) {
            throw new BadRequestException("You can only cancel your own bookings");
        }

        booking.setStatus(BookingStatus.CANCELLED);
        return mapToDTO(bookingRepository.save(booking));
    }

    @Override
    @Transactional
    public BookingDTO checkInGuest(UUID bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found with id: " + bookingId));

        booking.setStatus(BookingStatus.CHECKED_IN);
        Room room = booking.getRoom();
        room.setStatus(RoomStatus.OCCUPIED);
        roomRepository.save(room);

        return mapToDTO(bookingRepository.save(booking));
    }

    @Override
    @Transactional
    public BookingDTO checkOutGuest(UUID bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found with id: " + bookingId));

        booking.setStatus(BookingStatus.CHECKED_OUT);
        Room room = booking.getRoom();
        room.setStatus(RoomStatus.AVAILABLE);
        room.setHousekeepingStatus(HousekeepingStatus.DIRTY);
        roomRepository.save(room);

        return mapToDTO(bookingRepository.save(booking));
    }

    private BookingDTO mapToDTO(Booking booking) {
        BookingDTO dto = new BookingDTO();
        dto.setId(booking.getId());
        dto.setBookingReference(booking.getBookingReference());
        dto.setUserId(booking.getUser().getId());
        dto.setUserName(booking.getUser().getFirstName() + " " + booking.getUser().getLastName());
        dto.setUserEmail(booking.getUser().getEmail());
        dto.setRoomId(booking.getRoom().getId());
        dto.setRoomNumber(booking.getRoom().getRoomNumber());
        dto.setRoomTitle(booking.getRoom().getTitle());
        dto.setRoomType(booking.getRoom().getRoomType() != null ? booking.getRoom().getRoomType().name() : null);
        dto.setCheckInDate(booking.getCheckInDate());
        dto.setCheckOutDate(booking.getCheckOutDate());
        dto.setGuests(booking.getNumGuests());
        dto.setPricePerNight(booking.getRoom().getPricePerNight());
        dto.setTotalPrice(booking.getTotalAmount());
        dto.setDiscountAmount(booking.getDiscountAmount());
        dto.setFinalAmount(booking.getFinalAmount());
        dto.setBookingStatus(booking.getStatus() != null ? booking.getStatus().name() : null);

        Payment payment = paymentRepository.findByBookingId(booking.getId()).orElse(null);
        dto.setPaymentStatus(payment != null ? (payment.getPaymentStatus() != null ? payment.getPaymentStatus().name() : "PENDING") : "PENDING");

        dto.setCouponCode(booking.getCoupon() != null ? booking.getCoupon().getCode() : null);
        dto.setSpecialRequests(booking.getSpecialRequests());
        dto.setCreatedAt(booking.getCreatedAt());

        return dto;
    }
}
