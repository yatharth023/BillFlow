package com.billflow.service;

import java.time.Instant;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.billflow.model.Merchant;
import com.billflow.model.User;
import com.billflow.repository.MerchantRepository;
import com.billflow.repository.UserRepository;

@Service
public class MerchantService {
    @Autowired
    private MerchantRepository merchantRepository;

    @Autowired
    private UserRepository userRepository;

    public Merchant getMerchantProfile(String userId) {
        return merchantRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Merchant profile not found"));
    }

    public Merchant createMerchantProfile(String userId, Merchant merchantData) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (merchantRepository.findByUserId(userId).isPresent()) {
            throw new RuntimeException("Merchant profile already exists");
        }

        merchantData.setUser(user);
        merchantData.setCreatedAt(Instant.now());
        merchantData.setUpdatedAt(Instant.now());
        return merchantRepository.save(merchantData);
    }

    public Merchant updateMerchantProfile(String userId, Merchant details) {
        Merchant merchant = getMerchantProfile(userId);
        merchant.setBusinessName(details.getBusinessName());
        merchant.setBusinessEmail(details.getBusinessEmail());
        merchant.setBusinessPhone(details.getBusinessPhone());
        merchant.setUpdatedAt(Instant.now());
        return merchantRepository.save(merchant);
    }
}
