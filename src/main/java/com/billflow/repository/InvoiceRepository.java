package com.billflow.repository;

import java.util.List;
import org.springframework.data.mongodb.repository.MongoRepository;
import com.billflow.model.Invoice;
import org.springframework.stereotype.Repository;

@Repository
public interface InvoiceRepository extends MongoRepository<Invoice, String> {
    List<Invoice> findByUserId(String userId);
}
