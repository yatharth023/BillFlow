package com.billflow.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.aggregation.Aggregation;
import org.springframework.data.mongodb.core.aggregation.AggregationResults;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.stereotype.Service;

import com.billflow.model.Payment;
import com.billflow.model.Subscription;
import com.billflow.model.SubscriptionStatus;

@Service
public class AnalyticsService {
    @Autowired
    private MongoTemplate mongoTemplate;

    public BigDecimal getTotalRevenue() {
        Aggregation aggregation = Aggregation.newAggregation(
                Aggregation.match(Criteria.where("status").is("SUCCESS")),
                Aggregation.group().sum("amount").as("totalRevenue"));

        AggregationResults<Map> results = mongoTemplate.aggregate(aggregation, "payments", Map.class);
        if (results.getUniqueMappedResult() != null) {
            Object val = results.getUniqueMappedResult().get("totalRevenue");
            if (val instanceof Number) {
                // Handle different number types (Decimal128, Double, etc.)
                return new BigDecimal(val.toString());
            } else if (val instanceof String) {
                return new BigDecimal((String) val);
            }
        }
        return BigDecimal.ZERO;
    }

    public long getFailedPaymentsCount() {
        Aggregation aggregation = Aggregation.newAggregation(
                Aggregation.match(Criteria.where("status").is("FAILED")),
                Aggregation.count().as("count"));

        AggregationResults<Map> results = mongoTemplate.aggregate(aggregation, "payments", Map.class);
        if (results.getUniqueMappedResult() != null) {
            return Long.parseLong(results.getUniqueMappedResult().get("count").toString());
        }
        return 0;
    }

    public BigDecimal getMrr() {
        // Simple MRR: Sum of price of all ACTIVE subscriptions plans
        // Join Subscriptions with Plans
        Aggregation aggregation = Aggregation.newAggregation(
                Aggregation.match(Criteria.where("status").is(SubscriptionStatus.ACTIVE.toString())),
                Aggregation.lookup("plans", "plan.$id", "_id", "planDetails"),
                Aggregation.unwind("planDetails"),
                Aggregation.group().sum("planDetails.price").as("mrr"));

        AggregationResults<Map> results = mongoTemplate.aggregate(aggregation, "subscriptions", Map.class);
        if (results.getUniqueMappedResult() != null) {
            Object val = results.getUniqueMappedResult().get("mrr");
            if (val != null) {
                return new BigDecimal(val.toString());
            }
        }
        return BigDecimal.ZERO;
    }
}
