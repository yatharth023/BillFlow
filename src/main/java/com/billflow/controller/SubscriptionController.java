package com.billflow.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.billflow.model.Subscription;
import com.billflow.service.SubscriptionService;
import com.billflow.service.UserDetailsImpl;

@RestController
@RequestMapping("/subscriptions")
public class SubscriptionController {
    @Autowired
    private SubscriptionService subscriptionService;

    @PostMapping
    @PreAuthorize("hasRole('CUSTOMER')")
    public ResponseEntity<Subscription> createSubscription(@AuthenticationPrincipal UserDetailsImpl userDetails,
            @RequestBody Map<String, String> payload) {
        String planId = payload.get("planId");
        return ResponseEntity.ok(subscriptionService.createSubscription(userDetails.getId(), planId));
    }

    @GetMapping("/me")
    @PreAuthorize("hasRole('CUSTOMER')")
    public ResponseEntity<List<Subscription>> getMySubscriptions(@AuthenticationPrincipal UserDetailsImpl userDetails) {
        return ResponseEntity.ok(subscriptionService.getUserSubscriptions(userDetails.getId()));
    }

    @PutMapping("/{id}/cancel")
    @PreAuthorize("hasRole('CUSTOMER')")
    public ResponseEntity<Subscription> cancelSubscription(@AuthenticationPrincipal UserDetailsImpl userDetails,
            @PathVariable String id) {
        return ResponseEntity.ok(subscriptionService.cancelSubscription(userDetails.getId(), id));
    }
}
