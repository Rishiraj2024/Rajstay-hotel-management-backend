package com.luxurystay.hotel.repository;

import com.luxurystay.hotel.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, UUID> {
    Optional<Payment> findByBookingId(UUID bookingId);
    Optional<Payment> findByBooking_Id(UUID bookingId);
    Optional<Payment> findByTransactionId(String transactionId);
}
