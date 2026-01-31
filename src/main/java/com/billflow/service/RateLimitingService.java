package com.billflow.service;

import java.time.Duration;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.billflow.model.Subscription;
import com.billflow.model.User;
import com.billflow.repository.SubscriptionRepository;

import io.github.bucket4j.Bandwidth;
import io.github.bucket4j.Bucket;
import io.github.bucket4j.Refill;

@Service
public class RateLimitingService {
    @Autowired
    private SubscriptionRepository subscriptionRepository;

    private final Map<String, Bucket> cache = new ConcurrentHashMap<>();

    public Bucket resolveBucket(String userId) {
        return cache.computeIfAbsent(userId, this::newBucket);
    }

    private Bucket newBucket(String userId) {
        // Determine limit based on Plan using Subscription
        // For simplicity, default to 100 req/min if no active subscription
        // If active, use plan limit (e.g. 1000)

        long capacity = 100;

        // This is a simplified check. In real app, we check Plan details.
        // We can optimize by caching this info.
        try {
            if (userId != null && !userId.isEmpty()) {
                var subs = subscriptionRepository.findByUserId(userId);
                boolean hasActive = subs.stream().anyMatch(s -> "ACTIVE".equals(s.getStatus().toString()));
                if (hasActive) {
                    capacity = 1000;
                }
            }
        } catch (Exception e) {
            // Ignore DB errors and use default
        }

        Bandwidth limit = Bandwidth.classic(capacity, Refill.greedy(capacity, Duration.ofMinutes(1)));
        return Bucket.builder()
                .addLimit(limit)
                .build();
    }
}
