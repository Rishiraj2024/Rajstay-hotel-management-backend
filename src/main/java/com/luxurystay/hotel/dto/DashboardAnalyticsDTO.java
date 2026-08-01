package com.luxurystay.hotel.dto;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public class DashboardAnalyticsDTO {

    private BigDecimal totalRevenue;
    private BigDecimal monthlyRevenue;
    private Long todayBookings;
    private Long totalBookings;
    private Long totalRooms;
    private Long availableRooms;
    private Long occupiedRooms;
    private Long pendingPayments;
    private Long totalCustomers;

    private List<MonthlyRevenueItem> monthlyRevenueChart;
    private Map<String, Long> bookingStatusChart;
    private Map<String, Long> roomTypeDistributionChart;

    public DashboardAnalyticsDTO() {}

    public static class MonthlyRevenueItem {
        private String month; // e.g. "Jan", "Feb"
        private BigDecimal revenue;

        public MonthlyRevenueItem() {}

        public MonthlyRevenueItem(String month, BigDecimal revenue) {
            this.month = month;
            this.revenue = revenue;
        }

        public String getMonth() {
            return month;
        }

        public void setMonth(String month) {
            this.month = month;
        }

        public BigDecimal getRevenue() {
            return revenue;
        }

        public void setRevenue(BigDecimal revenue) {
            this.revenue = revenue;
        }
    }

    public BigDecimal getTotalRevenue() {
        return totalRevenue;
    }

    public void setTotalRevenue(BigDecimal totalRevenue) {
        this.totalRevenue = totalRevenue;
    }

    public BigDecimal getMonthlyRevenue() {
        return monthlyRevenue;
    }

    public void setMonthlyRevenue(BigDecimal monthlyRevenue) {
        this.monthlyRevenue = monthlyRevenue;
    }

    public Long getTodayBookings() {
        return todayBookings;
    }

    public void setTodayBookings(Long todayBookings) {
        this.todayBookings = todayBookings;
    }

    public Long getTotalBookings() {
        return totalBookings;
    }

    public void setTotalBookings(Long totalBookings) {
        this.totalBookings = totalBookings;
    }

    public Long getTotalRooms() {
        return totalRooms;
    }

    public void setTotalRooms(Long totalRooms) {
        this.totalRooms = totalRooms;
    }

    public Long getAvailableRooms() {
        return availableRooms;
    }

    public void setAvailableRooms(Long availableRooms) {
        this.availableRooms = availableRooms;
    }

    public Long getOccupiedRooms() {
        return occupiedRooms;
    }

    public void setOccupiedRooms(Long occupiedRooms) {
        this.occupiedRooms = occupiedRooms;
    }

    public Long getPendingPayments() {
        return pendingPayments;
    }

    public void setPendingPayments(Long pendingPayments) {
        this.pendingPayments = pendingPayments;
    }

    public Long getTotalCustomers() {
        return totalCustomers;
    }

    public void setTotalCustomers(Long totalCustomers) {
        this.totalCustomers = totalCustomers;
    }

    public List<MonthlyRevenueItem> getMonthlyRevenueChart() {
        return monthlyRevenueChart;
    }

    public void setMonthlyRevenueChart(List<MonthlyRevenueItem> monthlyRevenueChart) {
        this.monthlyRevenueChart = monthlyRevenueChart;
    }

    public Map<String, Long> getBookingStatusChart() {
        return bookingStatusChart;
    }

    public void setBookingStatusChart(Map<String, Long> bookingStatusChart) {
        this.bookingStatusChart = bookingStatusChart;
    }

    public Map<String, Long> getRoomTypeDistributionChart() {
        return roomTypeDistributionChart;
    }

    public void setRoomTypeDistributionChart(Map<String, Long> roomTypeDistributionChart) {
        this.roomTypeDistributionChart = roomTypeDistributionChart;
    }
}
