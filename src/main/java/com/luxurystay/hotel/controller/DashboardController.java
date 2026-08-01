package com.luxurystay.hotel.controller;

import com.luxurystay.hotel.dto.ApiResponse;
import com.luxurystay.hotel.dto.DashboardAnalyticsDTO;
import com.luxurystay.hotel.service.DashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api")
public class DashboardController {

    @Autowired
    private DashboardService dashboardService;

    @GetMapping("/admin/dashboard")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<DashboardAnalyticsDTO>> getAdminDashboard() {
        DashboardAnalyticsDTO analytics = dashboardService.getDashboardAnalytics();
        return ResponseEntity.ok(ApiResponse.success("Dashboard analytics fetched successfully", analytics));
    }

    @GetMapping("/staff/dashboard")
    @PreAuthorize("hasAnyRole('STAFF', 'ADMIN')")
    public ResponseEntity<ApiResponse<DashboardAnalyticsDTO>> getStaffDashboard() {
        DashboardAnalyticsDTO analytics = dashboardService.getDashboardAnalytics();
        return ResponseEntity.ok(ApiResponse.success("Staff dashboard analytics fetched successfully", analytics));
    }
}
