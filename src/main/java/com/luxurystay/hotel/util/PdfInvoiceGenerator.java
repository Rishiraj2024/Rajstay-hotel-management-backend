package com.luxurystay.hotel.util;

import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import com.luxurystay.hotel.entity.Booking;
import com.luxurystay.hotel.entity.Invoice;
import org.springframework.stereotype.Component;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.math.BigDecimal;
import java.time.format.DateTimeFormatter;

@Component
public class PdfInvoiceGenerator {

    public byte[] generateInvoicePdf(Invoice invoice) throws DocumentException {
        Document document = new Document(PageSize.A4);
        ByteArrayOutputStream out = new ByteArrayOutputStream();

        PdfWriter.getInstance(document, out);
        document.open();

        Font headerFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 20, new Color(11, 25, 44));
        Font subHeaderFont = FontFactory.getFont(FontFactory.HELVETICA, 11, new Color(100, 100, 100));
        Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 14, new Color(212, 175, 55));
        Font boldFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 10, Color.BLACK);
        Font normalFont = FontFactory.getFont(FontFactory.HELVETICA, 10, Color.BLACK);

        // Header Table
        PdfPTable headerTable = new PdfPTable(2);
        headerTable.setWidthPercentage(100);

        PdfPCell cellLeft = new PdfPCell();
        cellLeft.setBorder(Rectangle.NO_BORDER);
        cellLeft.addElement(new Paragraph("LUXURYSTAY HOTEL", headerFont));
        cellLeft.addElement(new Paragraph("5-Star Luxury Resort & Suites", subHeaderFont));
        headerTable.addCell(cellLeft);

        String issuedDateStr = invoice.getIssuedAt() != null 
                ? invoice.getIssuedAt().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")) 
                : "N/A";

        PdfPCell cellRight = new PdfPCell();
        cellRight.setBorder(Rectangle.NO_BORDER);
        cellRight.setHorizontalAlignment(Element.ALIGN_RIGHT);
        cellRight.addElement(new Paragraph("INVOICE", titleFont));
        cellRight.addElement(new Paragraph("Invoice #: " + (invoice.getInvoiceNumber() != null ? invoice.getInvoiceNumber() : "INV-000"), boldFont));
        cellRight.addElement(new Paragraph("Date: " + issuedDateStr, normalFont));
        headerTable.addCell(cellRight);

        document.add(headerTable);
        document.add(new Paragraph(" "));
        document.add(new Paragraph("----------------------------------------------------------------------------------------------------------------"));

        Booking booking = invoice.getBooking();

        String userName = "Guest Customer";
        String userEmail = "N/A";
        String userPhone = "N/A";
        String bookingRef = "N/A";
        String checkInStr = "N/A";
        String checkOutStr = "N/A";
        int guests = 1;
        String roomTitle = "Standard Suite";
        String roomNumber = "N/A";
        BigDecimal pricePerNight = BigDecimal.ZERO;
        BigDecimal totalAmount = BigDecimal.ZERO;

        if (booking != null) {
            bookingRef = booking.getBookingReference() != null ? booking.getBookingReference() : "N/A";
            checkInStr = booking.getCheckInDate() != null ? booking.getCheckInDate().toString() : "N/A";
            checkOutStr = booking.getCheckOutDate() != null ? booking.getCheckOutDate().toString() : "N/A";
            guests = booking.getNumGuests() != null ? booking.getNumGuests() : 1;
            totalAmount = booking.getFinalAmount() != null ? booking.getFinalAmount() : BigDecimal.ZERO;

            if (booking.getUser() != null) {
                userName = (booking.getUser().getFirstName() != null ? booking.getUser().getFirstName() : "") + " " +
                           (booking.getUser().getLastName() != null ? booking.getUser().getLastName() : "");
                if (userName.trim().isEmpty()) userName = "Guest Customer";
                userEmail = booking.getUser().getEmail() != null ? booking.getUser().getEmail() : "N/A";
                userPhone = booking.getUser().getPhone() != null ? booking.getUser().getPhone() : "N/A";
            }

            if (booking.getRoom() != null) {
                roomTitle = booking.getRoom().getTitle() != null ? booking.getRoom().getTitle() : "Luxury Room";
                roomNumber = booking.getRoom().getRoomNumber() != null ? booking.getRoom().getRoomNumber() : "N/A";
                pricePerNight = booking.getRoom().getPricePerNight() != null ? booking.getRoom().getPricePerNight() : BigDecimal.ZERO;
            }
        }

        // Customer & Booking Info Table
        PdfPTable infoTable = new PdfPTable(2);
        infoTable.setWidthPercentage(100);
        infoTable.setSpacingBefore(15);
        infoTable.setSpacingAfter(15);

        PdfPCell custCell = new PdfPCell();
        custCell.setBorder(Rectangle.NO_BORDER);
        custCell.addElement(new Paragraph("BILLED TO:", boldFont));
        custCell.addElement(new Paragraph(userName, normalFont));
        custCell.addElement(new Paragraph("Email: " + userEmail, normalFont));
        custCell.addElement(new Paragraph("Phone: " + userPhone, normalFont));
        infoTable.addCell(custCell);

        PdfPCell bookCell = new PdfPCell();
        bookCell.setBorder(Rectangle.NO_BORDER);
        bookCell.addElement(new Paragraph("BOOKING DETAILS:", boldFont));
        bookCell.addElement(new Paragraph("Ref: " + bookingRef, normalFont));
        bookCell.addElement(new Paragraph("Check-in: " + checkInStr, normalFont));
        bookCell.addElement(new Paragraph("Check-out: " + checkOutStr, normalFont));
        bookCell.addElement(new Paragraph("Guests: " + guests, normalFont));
        infoTable.addCell(bookCell);

        document.add(infoTable);

        // Details Table
        PdfPTable table = new PdfPTable(4);
        table.setWidthPercentage(100);
        table.setWidths(new float[]{3, 1, 1.5f, 1.5f});

        addTableHeader(table, boldFont, "Item / Room Type", "Nights", "Price / Night", "Total Amount");

        long nights = 1;
        if (booking != null && booking.getCheckInDate() != null && booking.getCheckOutDate() != null) {
            nights = java.time.temporal.ChronoUnit.DAYS.between(booking.getCheckInDate(), booking.getCheckOutDate());
            if (nights <= 0) nights = 1;
        }

        table.addCell(new Phrase(roomTitle + " (" + roomNumber + ")", normalFont));
        table.addCell(new Phrase(String.valueOf(nights), normalFont));
        table.addCell(new Phrase("$" + pricePerNight, normalFont));
        table.addCell(new Phrase("$" + totalAmount, normalFont));

        document.add(table);

        // Summary Table
        PdfPTable summaryTable = new PdfPTable(2);
        summaryTable.setWidthPercentage(40);
        summaryTable.setHorizontalAlignment(Element.ALIGN_RIGHT);
        summaryTable.setSpacingBefore(15);

        BigDecimal subtotal = totalAmount;
        BigDecimal tax = invoice.getTaxAmount() != null ? invoice.getTaxAmount() : subtotal.multiply(new BigDecimal("0.10"));
        BigDecimal grandTotal = invoice.getTotalAmount() != null ? invoice.getTotalAmount() : subtotal.add(tax);

        summaryTable.addCell(new Phrase("Subtotal:", boldFont));
        summaryTable.addCell(new Phrase("$" + subtotal, normalFont));

        summaryTable.addCell(new Phrase("Tax (10%):", boldFont));
        summaryTable.addCell(new Phrase("$" + tax, normalFont));

        summaryTable.addCell(new Phrase("Grand Total:", boldFont));
        summaryTable.addCell(new Phrase("$" + grandTotal, boldFont));

        document.add(summaryTable);

        document.add(new Paragraph(" "));
        document.add(new Paragraph("Thank you for choosing LuxuryStay Hotel!", boldFont));

        document.close();
        return out.toByteArray();
    }

    private void addTableHeader(PdfPTable table, Font font, String... headers) {
        for (String header : headers) {
            PdfPCell cell = new PdfPCell();
            cell.setBackgroundColor(new Color(240, 240, 240));
            cell.setPhrase(new Phrase(header, font));
            cell.setPadding(6);
            table.addCell(cell);
        }
    }
}
