package com.billflow.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.billflow.model.RefreshToken;
import com.billflow.model.User;

public interface RefreshTokenRepository extends MongoRepository<RefreshToken, String> {
    Optional<RefreshToken> findByToken(String token);

    int deleteByUser(User user);
}
