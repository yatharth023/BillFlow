package com.billflow.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import java.time.Instant;

@Document(collection = "merchants")
@Data
public class Merchant {
    @Id
    private String id;

    @DBRef
    private User user; // Link to the user login

    @NotBlank
    private String businessName;

    @Email
    private String businessEmail;

    private String businessPhone;

    private String status = "ACTIVE"; // ACTIVE, SUSPENDED

    private Instant createdAt = Instant.now();
    private Instant updatedAt = Instant.now();
}
