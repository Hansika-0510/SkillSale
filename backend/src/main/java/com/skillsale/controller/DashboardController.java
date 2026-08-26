package com.skillsale.controller;

import com.skillsale.dto.dashboard.DashboardDTO;
import com.skillsale.service.DashboardService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping("/artisans/{artisanId}/dashboard")
    public ResponseEntity<DashboardDTO> getDashboard(@PathVariable Long artisanId) {
        return ResponseEntity.ok(dashboardService.getDashboard(artisanId));
    }
}
