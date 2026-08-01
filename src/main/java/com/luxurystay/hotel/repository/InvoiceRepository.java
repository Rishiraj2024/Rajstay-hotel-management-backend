package com.luxurystay.hotel.repository;

import com.luxurystay.hotel.entity.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface InvoiceRepository extends JpaRepository<Invoice, UUID> {
    Optional<Invoice> findByBookingId(UUID bookingId);
    Optional<Invoice> findByBooking_Id(UUID bookingId);
    Optional<Invoice> findByInvoiceNumber(String invoiceNumber);
}
