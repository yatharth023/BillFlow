package com.billflow.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.Instant;

@Document(collection = "payments")
@Data
public class Payment {
    @Id
    private String id;

    @DBRef
    private User user;

    @DBRef
    private Subscription subscription;

    private String razorpayOrderId;
    private String razorpayPaymentId;
    private String razorpaySignature;

    private BigDecimal amount;
    private String currency = "INR";

    private String status; // CREATED, SUCCESS, FAILED

    private Instant createdAt = Instant.now();
}
