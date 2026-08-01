package com.luxurystay.hotel.controller;

import com.luxurystay.hotel.dto.ApiResponse;
import com.luxurystay.hotel.dto.InvoiceDTO;
import com.luxurystay.hotel.service.InvoiceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api")
public class InvoiceController {

    @Autowired
    private InvoiceService invoiceService;

    @GetMapping("/public/invoices/booking/{bookingId}")
    public ResponseEntity<ApiResponse<InvoiceDTO>> getInvoiceByBookingId(@PathVariable UUID bookingId) {
        InvoiceDTO invoice = invoiceService.getInvoiceByBookingId(bookingId);
        return ResponseEntity.ok(ApiResponse.success("Invoice fetched successfully", invoice));
    }

    @GetMapping("/public/invoices/number/{number}")
    public ResponseEntity<ApiResponse<InvoiceDTO>> getInvoiceByNumber(@PathVariable String number) {
        InvoiceDTO invoice = invoiceService.getInvoiceByNumber(number);
        return ResponseEntity.ok(ApiResponse.success("Invoice fetched successfully", invoice));
    }

    @GetMapping("/public/invoices/download/{invoiceNumber}")
    public ResponseEntity<byte[]> downloadInvoicePdf(
            @PathVariable String invoiceNumber,
            @RequestParam(value = "download", defaultValue = "false") boolean download) {
        byte[] pdfBytes = invoiceService.generateInvoicePdf(invoiceNumber);

        String disposition = download ? "attachment" : "inline";

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, disposition + "; filename=Invoice-" + invoiceNumber + ".pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdfBytes);
    }
}
