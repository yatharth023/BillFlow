package com.billflow.service;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

import com.billflow.model.User;
import com.billflow.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoOperations;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.stereotype.Service;

import com.billflow.model.Invoice;
import com.billflow.model.Payment;
import com.billflow.repository.InvoiceRepository;

@Service
public class InvoiceService {
    @Autowired
    private InvoiceRepository invoiceRepository;

    @Autowired
    private NotificationService notificationService;

    @Autowired
    private UserRepository userRepository;


    public void generateInvoice(Payment payment) {
        Invoice invoice = new Invoice();
        invoice.setUser(payment.getUser());
        invoice.setUserId(payment.getUser().getId());
//        invoice.setUser(null);
//        invoice.setPayment(null);
        invoice.setSubscription(payment.getSubscription());
        invoice.setPayment(payment);
        invoice.setInvoiceNumber("INV-" + Instant.now().toEpochMilli());

        // Mock PDF generation
        String pdfUrl = "https://s3.amazonaws.com/billflow-invoices/" + invoice.getInvoiceNumber() + ".pdf";
        invoice.setPdfUrl(pdfUrl);

        invoiceRepository.save(invoice);

        notificationService.sendEmail(payment.getUser().getEmail(),
                "Invoice Generated",
                "Your invoice is ready: " + pdfUrl);
    }

    public List<Invoice> getUserInvoices(String userId) {
        return invoiceRepository.findByUserId(userId);
    }

    public Invoice getInvoice(String id) {
        return invoiceRepository.findById(id).orElseThrow(() -> new RuntimeException("Invoice not found"));
    }
}
