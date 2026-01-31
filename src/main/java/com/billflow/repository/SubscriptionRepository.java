package com.billflow.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.billflow.model.Subscription;

public interface SubscriptionRepository extends MongoRepository<Subscription, String> {
    List<Subscription> findByUserId(String userId);

    Optional<Subscription> findByRazorpaySubscriptionId(String rzpSubId);
}
