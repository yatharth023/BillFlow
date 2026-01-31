package com.billflow.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DBRef;

import java.time.Instant;

@Document(collection = "refreshtokens")
@Data
public class RefreshToken {
    @Id
    private String id;

    @DBRef
    private User user;

    private String token;

    private Instant expiryDate;
}
