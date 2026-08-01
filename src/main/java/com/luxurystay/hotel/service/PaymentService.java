package com.luxurystay.hotel.service;

import com.luxurystay.hotel.dto.PaymentDTO;
import com.luxurystay.hotel.dto.PaymentRequestDTO;

import java.util.UUID;

public interface PaymentService {
    PaymentDTO processPayment(PaymentRequestDTO paymentRequestDTO);
    PaymentDTO getPaymentByBookingId(UUID bookingId);
    PaymentDTO refundPayment(UUID paymentId);
}
