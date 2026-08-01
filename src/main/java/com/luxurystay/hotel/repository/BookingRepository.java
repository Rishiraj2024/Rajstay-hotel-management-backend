package com.luxurystay.hotel.repository;

import com.luxurystay.hotel.entity.Booking;
import com.luxurystay.hotel.entity.BookingStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface BookingRepository extends JpaRepository<Booking, UUID> {
    Optional<Booking> findByBookingReference(String bookingReference);
    List<Booking> findByUserId(UUID userId);
    List<Booking> findByUser_Id(UUID userId);
    List<Booking> findByUser_IdOrderByCreatedAtDesc(UUID userId);
    List<Booking> findByStatus(BookingStatus status);
    List<Booking> findByCheckInDate(LocalDate checkInDate);

    @Query("SELECT SUM(b.finalAmount) FROM Booking b WHERE b.status IN ('CONFIRMED', 'CHECKED_IN', 'CHECKED_OUT')")
    BigDecimal calculateTotalRevenue();

    @Query("SELECT COUNT(b) FROM Booking b WHERE b.checkInDate = CURRENT_DATE AND b.status IN ('CONFIRMED', 'CHECKED_IN')")
    long countTodayBookings();

    long countByStatus(BookingStatus status);
}
