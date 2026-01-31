package com.billflow.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;
import java.time.Instant;

@Document(collection = "plans")
@Data
public class Plan {
    @Id
    private String id;

    @NotBlank
    private String name;

    private String description;

    @NotNull
    @Positive
    private BigDecimal price;

    @NotBlank
    private String currency = "INR";

    @NotBlank
    private String interval; // MONTHLY, YEARLY

    private boolean active = true;

    // Limits
    private int maxUsers;
    private int maxStorageGb;

    private Instant createdAt = Instant.now();
}
