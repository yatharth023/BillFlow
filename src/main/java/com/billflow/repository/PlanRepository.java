package com.billflow.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.billflow.model.Plan;

public interface PlanRepository extends MongoRepository<Plan, String> {
    List<Plan> findByActive(boolean active);
}
