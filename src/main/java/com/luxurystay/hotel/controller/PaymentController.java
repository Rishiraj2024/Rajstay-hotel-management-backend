package com.luxurystay.hotel.controller;

import com.luxurystay.hotel.dto.ApiResponse;
import com.luxurystay.hotel.dto.PaymentDTO;
import com.luxurystay.hotel.dto.PaymentRequestDTO;
import com.luxurystay.hotel.service.PaymentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping("/customer/payments/process")
    public ResponseEntity<ApiResponse<PaymentDTO>> processPayment(@Valid @RequestBody PaymentRequestDTO paymentRequestDTO) {
        PaymentDTO payment = paymentService.processPayment(paymentRequestDTO);
        return ResponseEntity.ok(ApiResponse.success("Payment processed successfully", payment));
    }

    @GetMapping("/customer/payments/booking/{bookingId}")
    public ResponseEntity<ApiResponse<PaymentDTO>> getPaymentByBookingId(@PathVariable UUID bookingId) {
        PaymentDTO payment = paymentService.getPaymentByBookingId(bookingId);
        return ResponseEntity.ok(ApiResponse.success("Payment details fetched successfully", payment));
    }

    @PostMapping("/admin/payments/{paymentId}/refund")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<PaymentDTO>> refundPayment(@PathVariable UUID paymentId) {
        PaymentDTO refunded = paymentService.refundPayment(paymentId);
        return ResponseEntity.ok(ApiResponse.success("Payment refunded successfully", refunded));
    }
}
