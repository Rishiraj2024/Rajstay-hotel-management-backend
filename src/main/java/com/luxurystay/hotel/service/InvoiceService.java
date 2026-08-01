package com.luxurystay.hotel.service;

import com.luxurystay.hotel.dto.InvoiceDTO;

import java.util.UUID;

public interface InvoiceService {
    InvoiceDTO getInvoiceByBookingId(UUID bookingId);
    InvoiceDTO getInvoiceByNumber(String invoiceNumber);
    byte[] generateInvoicePdf(String invoiceNumber);
}
