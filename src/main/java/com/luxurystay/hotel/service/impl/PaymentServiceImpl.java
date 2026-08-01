package com.luxurystay.hotel.service.impl;

import com.luxurystay.hotel.dto.PaymentDTO;
import com.luxurystay.hotel.dto.PaymentRequestDTO;
import com.luxurystay.hotel.entity.*;
import com.luxurystay.hotel.exception.BadRequestException;
import com.luxurystay.hotel.exception.ResourceNotFoundException;
import com.luxurystay.hotel.repository.BookingRepository;
import com.luxurystay.hotel.repository.InvoiceRepository;
import com.luxurystay.hotel.repository.PaymentRepository;
import com.luxurystay.hotel.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.UUID;

@Service
public class PaymentServiceImpl implements PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private InvoiceRepository invoiceRepository;

    @Override
    @Transactional
    public PaymentDTO processPayment(PaymentRequestDTO paymentRequestDTO) {
        Booking booking = bookingRepository.findById(paymentRequestDTO.getBookingId())
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found with id: " + paymentRequestDTO.getBookingId()));

        if (paymentRepository.findByBookingId(booking.getId()).isPresent()) {
            throw new BadRequestException("Payment has already been processed for this booking");
        }

        Payment payment = new Payment();
        payment.setBooking(booking);
        payment.setTransactionId("TXN-" + System.currentTimeMillis());
        payment.setPaymentMethod(paymentRequestDTO.getPaymentMethod());
        payment.setAmount(booking.getFinalAmount());
        payment.setPaymentStatus(PaymentStatus.COMPLETED);

        Payment savedPayment = paymentRepository.save(payment);

        // Update booking status
        booking.setStatus(BookingStatus.CONFIRMED);
        bookingRepository.save(booking);

        // Create Invoice with consistent invoice number format matching booking reference
        if (invoiceRepository.findByBookingId(booking.getId()).isEmpty()) {
            Invoice invoice = new Invoice();
            invoice.setBooking(booking);
            invoice.setInvoiceNumber("INV-" + booking.getBookingReference());
            BigDecimal tax = booking.getFinalAmount().multiply(new BigDecimal("0.10")); // 10% tax
            invoice.setTaxAmount(tax);
            invoice.setTotalAmount(booking.getFinalAmount().add(tax));
            invoice.setPdfPath("/api/public/invoices/download/INV-" + booking.getBookingReference());
            invoiceRepository.save(invoice);
        }

        return mapToDTO(savedPayment);
    }

    @Override
    public PaymentDTO getPaymentByBookingId(UUID bookingId) {
        Payment payment = paymentRepository.findByBookingId(bookingId)
                .orElseThrow(() -> new ResourceNotFoundException("Payment not found for booking id: " + bookingId));
        return mapToDTO(payment);
    }

    @Override
    @Transactional
    public PaymentDTO refundPayment(UUID paymentId) {
        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new ResourceNotFoundException("Payment not found with id: " + paymentId));

        payment.setPaymentStatus(PaymentStatus.REFUNDED);
        Booking booking = payment.getBooking();
        booking.setStatus(BookingStatus.CANCELLED);
        bookingRepository.save(booking);

        return mapToDTO(paymentRepository.save(payment));
    }

    private PaymentDTO mapToDTO(Payment payment) {
        PaymentDTO dto = new PaymentDTO();
        dto.setId(payment.getId());
        dto.setTransactionId(payment.getTransactionId());
        dto.setBookingId(payment.getBooking().getId());
        dto.setBookingReference(payment.getBooking().getBookingReference());
        dto.setAmount(payment.getAmount());
        dto.setPaymentMethod(payment.getPaymentMethod());
        dto.setPaymentStatus(payment.getPaymentStatus() != null ? payment.getPaymentStatus().name() : null);
        dto.setPaymentDate(payment.getPaymentDate());
        return dto;
    }
}
