package com.billflow.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Document(collection = "invoices")
@Data
public class Invoice {
    @Id
    private String id;

    private String userId;

    @DBRef
    private User user;

    @DBRef
    private Subscription subscription;

    @DBRef
    private Payment payment;

    private String invoiceNumber;
    private String pdfUrl; // Mocked S3 URL

    private Instant createdAt = Instant.now();
}
