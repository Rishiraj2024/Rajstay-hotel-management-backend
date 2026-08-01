package com.luxurystay.hotel.controller;

import com.luxurystay.hotel.dto.ApiResponse;
import com.luxurystay.hotel.dto.BookingDTO;
import com.luxurystay.hotel.dto.BookingRequestDTO;
import com.luxurystay.hotel.service.BookingService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @PostMapping("/customer/bookings")
    public ResponseEntity<ApiResponse<BookingDTO>> createBooking(
            @RequestParam UUID userId,
            @Valid @RequestBody BookingRequestDTO requestDTO) {
        BookingDTO booking = bookingService.createBooking(userId, requestDTO);
        return ResponseEntity.ok(ApiResponse.success("Booking created successfully", booking));
    }

    @GetMapping("/customer/bookings/user/{userId}")
    public ResponseEntity<ApiResponse<List<BookingDTO>>> getUserBookings(@PathVariable UUID userId) {
        List<BookingDTO> bookings = bookingService.getUserBookings(userId);
        return ResponseEntity.ok(ApiResponse.success("User bookings fetched successfully", bookings));
    }

    @GetMapping("/public/bookings/reference/{reference}")
    public ResponseEntity<ApiResponse<BookingDTO>> getBookingByReference(@PathVariable String reference) {
        BookingDTO booking = bookingService.getBookingByReference(reference);
        return ResponseEntity.ok(ApiResponse.success("Booking fetched successfully", booking));
    }

    @GetMapping("/public/bookings/{id}")
    public ResponseEntity<ApiResponse<BookingDTO>> getBookingById(@PathVariable UUID id) {
        BookingDTO booking = bookingService.getBookingById(id);
        return ResponseEntity.ok(ApiResponse.success("Booking fetched successfully", booking));
    }

    @PostMapping("/customer/bookings/{id}/cancel")
    public ResponseEntity<ApiResponse<BookingDTO>> cancelBooking(@PathVariable UUID id, @RequestParam UUID userId) {
        BookingDTO cancelled = bookingService.cancelBooking(id, userId);
        return ResponseEntity.ok(ApiResponse.success("Booking cancelled successfully", cancelled));
    }

    @GetMapping("/admin/bookings")
    @PreAuthorize("hasAnyRole('STAFF', 'ADMIN')")
    public ResponseEntity<ApiResponse<List<BookingDTO>>> getAllBookings() {
        List<BookingDTO> bookings = bookingService.getAllBookings();
        return ResponseEntity.ok(ApiResponse.success("All bookings fetched successfully", bookings));
    }

    @PatchMapping("/admin/bookings/{id}/status")
    @PreAuthorize("hasAnyRole('STAFF', 'ADMIN')")
    public ResponseEntity<ApiResponse<BookingDTO>> updateBookingStatus(@PathVariable UUID id, @RequestParam String status) {
        BookingDTO updated = bookingService.updateBookingStatus(id, status);
        return ResponseEntity.ok(ApiResponse.success("Booking status updated successfully", updated));
    }

    @PostMapping("/staff/bookings/{id}/check-in")
    @PreAuthorize("hasAnyRole('STAFF', 'ADMIN')")
    public ResponseEntity<ApiResponse<BookingDTO>> checkInGuest(@PathVariable UUID id) {
        BookingDTO updated = bookingService.checkInGuest(id);
        return ResponseEntity.ok(ApiResponse.success("Guest checked in successfully", updated));
    }

    @PostMapping("/staff/bookings/{id}/check-out")
    @PreAuthorize("hasAnyRole('STAFF', 'ADMIN')")
    public ResponseEntity<ApiResponse<BookingDTO>> checkOutGuest(@PathVariable UUID id) {
        BookingDTO updated = bookingService.checkOutGuest(id);
        return ResponseEntity.ok(ApiResponse.success("Guest checked out successfully", updated));
    }
}
