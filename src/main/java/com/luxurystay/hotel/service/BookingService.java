package com.luxurystay.hotel.service;

import com.luxurystay.hotel.dto.BookingDTO;
import com.luxurystay.hotel.dto.BookingRequestDTO;

import java.util.List;
import java.util.UUID;

public interface BookingService {
    BookingDTO createBooking(UUID userId, BookingRequestDTO requestDTO);
    BookingDTO getBookingById(UUID id);
    BookingDTO getBookingByReference(String reference);
    List<BookingDTO> getUserBookings(UUID userId);
    List<BookingDTO> getAllBookings();
    BookingDTO updateBookingStatus(UUID id, String status);
    BookingDTO cancelBooking(UUID id, UUID userId);
    BookingDTO checkInGuest(UUID bookingId);
    BookingDTO checkOutGuest(UUID bookingId);
}
