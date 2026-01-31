package com.billflow.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.billflow.model.Merchant;
import org.springframework.stereotype.Repository;

@Repository
public interface MerchantRepository extends MongoRepository<Merchant, String> {
    Optional<Merchant> findByUserId(String userId);
}
