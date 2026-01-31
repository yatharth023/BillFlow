package com.billflow.controller;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.billflow.service.AnalyticsService;

@RestController
@RequestMapping("/admin/analytics")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {
    @Autowired
    private AnalyticsService analyticsService;

    @GetMapping("/revenue")
    public ResponseEntity<Map<String, BigDecimal>> getTotalRevenue() {
        Map<String, BigDecimal> response = new HashMap<>();
        response.put("totalRevenue", analyticsService.getTotalRevenue());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/mrr")
    public ResponseEntity<Map<String, BigDecimal>> getMrr() {
        Map<String, BigDecimal> response = new HashMap<>();
        response.put("mrr", analyticsService.getMrr());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/failed-payments")
    public ResponseEntity<Map<String, Long>> getFailedPayments() {
        Map<String, Long> response = new HashMap<>();
        response.put("failedPayments", analyticsService.getFailedPaymentsCount());
        return ResponseEntity.ok(response);
    }
}
