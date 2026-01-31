package com.billflow.controller;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.billflow.model.Merchant;
import com.billflow.service.MerchantService;
import com.billflow.service.UserDetailsImpl;

@RestController
@RequestMapping("/merchants")
public class MerchantController {
    @Autowired
    private MerchantService merchantService;

    @PostMapping
    @PreAuthorize("hasRole('MERCHANT') or hasRole('ADMIN')")
    public ResponseEntity<Merchant> createMerchantProfile(@AuthenticationPrincipal UserDetailsImpl userDetails,
            @Valid @RequestBody Merchant merchant) {
        return ResponseEntity.ok(merchantService.createMerchantProfile(userDetails.getId(), merchant));
    }

    @GetMapping("/me")
    @PreAuthorize("hasRole('MERCHANT') or hasRole('ADMIN')")
    public ResponseEntity<Merchant> getMyProfile(@AuthenticationPrincipal UserDetailsImpl userDetails) {
        return ResponseEntity.ok(merchantService.getMerchantProfile(userDetails.getId()));
    }

    @PutMapping("/me")
    @PreAuthorize("hasRole('MERCHANT') or hasRole('ADMIN')")
    public ResponseEntity<Merchant> updateMyProfile(@AuthenticationPrincipal UserDetailsImpl userDetails,
            @Valid @RequestBody Merchant merchant) {
        return ResponseEntity.ok(merchantService.updateMerchantProfile(userDetails.getId(), merchant));
    }
}
