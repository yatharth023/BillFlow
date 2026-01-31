package com.billflow.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Document(collection = "subscriptions")
@Data
public class Subscription {
    @Id
    private String id;

    @DBRef
    private User user;

    @DBRef
    private Plan plan;

    private SubscriptionStatus status = SubscriptionStatus.CREATED;

    private Instant currentPeriodStart;
    private Instant currentPeriodEnd;

    private String razorpaySubscriptionId;

    private boolean autoRenew = true;

    private Instant createdAt = Instant.now();
    private Instant updatedAt = Instant.now();
}
