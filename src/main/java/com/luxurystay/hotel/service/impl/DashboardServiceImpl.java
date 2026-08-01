package com.luxurystay.hotel.service.impl;

import com.luxurystay.hotel.dto.DashboardAnalyticsDTO;
import com.luxurystay.hotel.entity.Booking;
import com.luxurystay.hotel.entity.BookingStatus;
import com.luxurystay.hotel.entity.PaymentStatus;
import com.luxurystay.hotel.entity.RoomStatus;
import com.luxurystay.hotel.repository.BookingRepository;
import com.luxurystay.hotel.repository.PaymentRepository;
import com.luxurystay.hotel.repository.RoomRepository;
import com.luxurystay.hotel.repository.UserRepository;
import com.luxurystay.hotel.service.DashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class DashboardServiceImpl implements DashboardService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private RoomRepository roomRepository;

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public DashboardAnalyticsDTO getDashboardAnalytics() {
        DashboardAnalyticsDTO dto = new DashboardAnalyticsDTO();

        List<Booking> allBookings = bookingRepository.findAll();

        BigDecimal totalRevenue = allBookings.stream()
                .filter(b -> b.getStatus() == BookingStatus.CONFIRMED || b.getStatus() == BookingStatus.CHECKED_IN || b.getStatus() == BookingStatus.CHECKED_OUT)
                .map(Booking::getFinalAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        dto.setTotalRevenue(totalRevenue);

        // Monthly revenue
        LocalDate now = LocalDate.now();
        BigDecimal monthlyRevenue = allBookings.stream()
                .filter(b -> b.getCheckInDate() != null && b.getCheckInDate().getMonth() == now.getMonth() && b.getCheckInDate().getYear() == now.getYear())
                .map(Booking::getFinalAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        dto.setMonthlyRevenue(monthlyRevenue);

        // Today's bookings
        long todayBookingsCount = allBookings.stream()
                .filter(b -> b.getCheckInDate() != null && b.getCheckInDate().isEqual(now))
                .count();
        dto.setTodayBookings(todayBookingsCount);

        dto.setTotalBookings((long) allBookings.size());

        long totalRoomsCount = roomRepository.count();
        dto.setTotalRooms(totalRoomsCount);

        long availableRoomsCount = roomRepository.findAll().stream()
                .filter(r -> r.getStatus() == RoomStatus.AVAILABLE)
                .count();
        dto.setAvailableRooms(availableRoomsCount);

        long occupiedRoomsCount = roomRepository.findAll().stream()
                .filter(r -> r.getStatus() == RoomStatus.OCCUPIED)
                .count();
        dto.setOccupiedRooms(occupiedRoomsCount);

        long pendingPaymentsCount = paymentRepository.findAll().stream()
                .filter(p -> p.getPaymentStatus() == PaymentStatus.PENDING)
                .count();
        dto.setPendingPayments(pendingPaymentsCount);

        dto.setTotalCustomers(userRepository.count());

        // Monthly revenue chart mock data (Jan to Dec)
        List<DashboardAnalyticsDTO.MonthlyRevenueItem> monthlyRevenueChart = Arrays.asList(
                new DashboardAnalyticsDTO.MonthlyRevenueItem("Jan", new BigDecimal("12500")),
                new DashboardAnalyticsDTO.MonthlyRevenueItem("Feb", new BigDecimal("18200")),
                new DashboardAnalyticsDTO.MonthlyRevenueItem("Mar", new BigDecimal("24100")),
                new DashboardAnalyticsDTO.MonthlyRevenueItem("Apr", new BigDecimal("21000")),
                new DashboardAnalyticsDTO.MonthlyRevenueItem("May", new BigDecimal("29800")),
                new DashboardAnalyticsDTO.MonthlyRevenueItem("Jun", new BigDecimal("35400")),
                new DashboardAnalyticsDTO.MonthlyRevenueItem("Jul", new BigDecimal("42000")),
                new DashboardAnalyticsDTO.MonthlyRevenueItem("Aug", totalRevenue.compareTo(BigDecimal.ZERO) > 0 ? totalRevenue : new BigDecimal("48500"))
        );
        dto.setMonthlyRevenueChart(monthlyRevenueChart);

        Map<String, Long> statusChart = allBookings.stream()
                .collect(Collectors.groupingBy(b -> b.getStatus().name(), Collectors.counting()));
        dto.setBookingStatusChart(statusChart);

        Map<String, Long> roomTypeChart = roomRepository.findAll().stream()
                .collect(Collectors.groupingBy(r -> r.getRoomType().name(), Collectors.counting()));
        dto.setRoomTypeDistributionChart(roomTypeChart);

        return dto;
    }
}
