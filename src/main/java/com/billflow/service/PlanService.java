package com.billflow.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.billflow.model.Plan;
import com.billflow.repository.PlanRepository;

@Service
public class PlanService {
    @Autowired
    private PlanRepository planRepository;

    @Cacheable("plans")
    public List<Plan> getAllPlans() {
        return planRepository.findByActive(true);
    }

    // Admin only
    public Plan createPlan(Plan plan) {
        return planRepository.save(plan);
    }

    public Plan getPlan(String id) {
        return planRepository.findById(id).orElseThrow(() -> new RuntimeException("Plan not found"));
    }
}
