package com.luxurystay.hotel.service.impl;

import com.luxurystay.hotel.dto.InvoiceDTO;
import com.luxurystay.hotel.entity.Booking;
import com.luxurystay.hotel.entity.Invoice;
import com.luxurystay.hotel.exception.ResourceNotFoundException;
import com.luxurystay.hotel.repository.BookingRepository;
import com.luxurystay.hotel.repository.InvoiceRepository;
import com.luxurystay.hotel.service.InvoiceService;
import com.luxurystay.hotel.util.PdfInvoiceGenerator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

@Service
public class InvoiceServiceImpl implements InvoiceService {

    @Autowired
    private InvoiceRepository invoiceRepository;

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private PdfInvoiceGenerator pdfInvoiceGenerator;

    @Override
    @Transactional
    public InvoiceDTO getInvoiceByBookingId(UUID bookingId) {
        Invoice invoice = invoiceRepository.findByBookingId(bookingId)
                .orElseGet(() -> {
                    Booking booking = bookingRepository.findById(bookingId)
                            .orElseThrow(() -> new ResourceNotFoundException("Booking not found with id: " + bookingId));
                    return createInvoiceForBooking(booking);
                });
        return mapToDTO(invoice);
    }

    @Override
    @Transactional
    public InvoiceDTO getInvoiceByNumber(String invoiceNumber) {
        Invoice invoice = findOrCreateInvoice(invoiceNumber);
        return mapToDTO(invoice);
    }

    @Override
    @Transactional(readOnly = true)
    public byte[] generateInvoicePdf(String invoiceNumber) {
        Invoice invoice = findOrCreateInvoice(invoiceNumber);
        try {
            return pdfInvoiceGenerator.generateInvoicePdf(invoice);
        } catch (Exception e) {
            throw new RuntimeException("Error generating PDF invoice", e);
        }
    }

    private Invoice findOrCreateInvoice(String invoiceNumber) {
        if (invoiceNumber == null || invoiceNumber.trim().isEmpty()) {
            throw new ResourceNotFoundException("Invoice number cannot be empty");
        }

        String cleanNumber = invoiceNumber.trim();
        String bookingRef = cleanNumber.startsWith("INV-") ? cleanNumber.substring(4) : cleanNumber;

        // 1. Try finding by exact invoice number
        Optional<Invoice> existingByNum = invoiceRepository.findByInvoiceNumber(cleanNumber);
        if (existingByNum.isPresent()) {
            return existingByNum.get();
        }

        // 2. Try finding by "INV-" + bookingRef
        Optional<Invoice> existingByInvNum = invoiceRepository.findByInvoiceNumber("INV-" + bookingRef);
        if (existingByInvNum.isPresent()) {
            return existingByInvNum.get();
        }

        // 3. Try finding by plain bookingRef
        Optional<Invoice> existingByRef = invoiceRepository.findByInvoiceNumber(bookingRef);
        if (existingByRef.isPresent()) {
            return existingByRef.get();
        }

        // 4. Find booking by reference
        Booking booking = bookingRepository.findByBookingReference(bookingRef)
                .orElseGet(() -> bookingRepository.findByBookingReference(cleanNumber)
                        .orElseThrow(() -> new ResourceNotFoundException("Invoice or Booking not found for reference: " + cleanNumber)));

        // 5. Check if invoice already exists for this booking ID (prevents duplicate key constraint)
        Optional<Invoice> existingByBooking = invoiceRepository.findByBookingId(booking.getId());
        if (existingByBooking.isPresent()) {
            return existingByBooking.get();
        }

        // 6. Only create new invoice if absolutely no invoice exists for this booking
        return createInvoiceForBooking(booking);
    }

    private Invoice createInvoiceForBooking(Booking booking) {
        Optional<Invoice> existing = invoiceRepository.findByBookingId(booking.getId());
        if (existing.isPresent()) {
            return existing.get();
        }

        BigDecimal finalAmount = booking.getFinalAmount() != null ? booking.getFinalAmount() : BigDecimal.ZERO;
        BigDecimal tax = finalAmount.multiply(new BigDecimal("0.10"));
        BigDecimal grandTotal = finalAmount.add(tax);

        Invoice invoice = new Invoice();
        invoice.setInvoiceNumber("INV-" + booking.getBookingReference());
        invoice.setBooking(booking);
        invoice.setTaxAmount(tax);
        invoice.setTotalAmount(grandTotal);
        invoice.setPdfPath("/api/public/invoices/download/INV-" + booking.getBookingReference());

        return invoiceRepository.save(invoice);
    }

    private InvoiceDTO mapToDTO(Invoice invoice) {
        InvoiceDTO dto = new InvoiceDTO();
        dto.setId(invoice.getId());
        dto.setInvoiceNumber(invoice.getInvoiceNumber());
        dto.setBookingId(invoice.getBooking().getId());
        dto.setBookingReference(invoice.getBooking().getBookingReference());
        dto.setCustomerName(invoice.getBooking().getUser().getFirstName() + " " + invoice.getBooking().getUser().getLastName());
        dto.setCustomerEmail(invoice.getBooking().getUser().getEmail());
        dto.setCustomerPhone(invoice.getBooking().getUser().getPhone());
        dto.setRoomTitle(invoice.getBooking().getRoom().getTitle());
        dto.setAmount(invoice.getBooking().getFinalAmount());
        dto.setTaxAmount(invoice.getTaxAmount());
        dto.setGrandTotal(invoice.getTotalAmount());
        dto.setPdfUrl(invoice.getPdfPath());
        dto.setIssuedAt(invoice.getIssuedAt());
        return dto;
    }
}
