package com.billflow.service;

import java.time.Instant;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.billflow.model.Plan;
import com.billflow.model.Subscription;
import com.billflow.model.SubscriptionStatus;
import com.billflow.model.User;
import com.billflow.repository.PlanRepository;
import com.billflow.repository.SubscriptionRepository;
import com.billflow.repository.UserRepository;

@Service
@Transactional
public class SubscriptionService {
    @Autowired
    private SubscriptionRepository subscriptionRepository;

    @Autowired
    private PlanRepository planRepository;

    @Autowired
    private UserRepository userRepository;

    public Subscription createSubscription(String userId, String planId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Plan plan = planRepository.findById(planId)
                .orElseThrow(() -> new RuntimeException("Plan not found"));

        Subscription subscription = new Subscription();
        subscription.setUser(user);
        subscription.setPlan(plan);
        subscription.setStatus(SubscriptionStatus.CREATED);
        subscription.setCreatedAt(Instant.now());

        // Logical start for billing would happen after payment usually
        return subscriptionRepository.save(subscription);
    }

    public List<Subscription> getUserSubscriptions(String userId) {
        return subscriptionRepository.findByUserId(userId);
    }

    public Subscription cancelSubscription(String userId, String subscriptionId) {
        Subscription subscription = subscriptionRepository.findById(subscriptionId)
                .orElseThrow(() -> new RuntimeException("Subscription not found"));

        if (!subscription.getUser().getId().equals(userId)) {
            throw new RuntimeException("Unauthorized");
        }

        subscription.setStatus(SubscriptionStatus.CANCELED);
        subscription.setAutoRenew(false);
        subscription.setUpdatedAt(Instant.now());
        return subscriptionRepository.save(subscription);
    }
}
