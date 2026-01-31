package com.billflow.service;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.billflow.model.Payment;
import com.billflow.model.Subscription;
import com.billflow.model.SubscriptionStatus;
import com.billflow.repository.PaymentRepository;
import com.billflow.repository.SubscriptionRepository;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.Utils;

import jakarta.annotation.PostConstruct;
import java.math.BigDecimal;
import java.time.Instant;

@Service
public class PaymentService {
    @Value("${razorpay.key}")
    private String key;

    @Value("${razorpay.secret}")
    private String secret;

    private RazorpayClient razorpayClient;

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private SubscriptionRepository subscriptionRepository;

    @Autowired
    private InvoiceService invoiceService;

    @Autowired
    NotificationService notificationService;

    @PostConstruct
    public void init() {
        try {
            this.razorpayClient = new RazorpayClient(key, secret);
        } catch (Exception e) {
            // Handle error configuration
            System.err.println("Razorpay Client Init Failed: " + e.getMessage());
        }
    }

    @Transactional
    public Payment createOrder(String subscriptionId) throws Exception {
        if (razorpayClient == null) {
            throw new RuntimeException("Razorpay Client not initialized. Check API keys.");
        }

        Subscription subscription = subscriptionRepository.findById(subscriptionId)
                .orElseThrow(() -> new RuntimeException("Subscription not found"));

        BigDecimal amount = subscription.getPlan().getPrice();

        JSONObject orderRequest = new JSONObject();
        orderRequest.put("amount", amount.multiply(new BigDecimal("100"))); // in paise
        orderRequest.put("currency", "INR");
        orderRequest.put("receipt", "txn_" + System.currentTimeMillis());

        Order order = razorpayClient.orders.create(orderRequest);

        Payment payment = new Payment();
        payment.setUser(subscription.getUser());
        payment.setSubscription(subscription);
        payment.setRazorpayOrderId(order.get("id"));
        payment.setAmount(amount);
        payment.setStatus("CREATED");

        return paymentRepository.save(payment);
    }

    @Transactional
    public boolean verifyPayment(String orderId, String paymentId, String signature) {

        Payment payment = paymentRepository.findByRazorpayOrderId(orderId)
                .orElseThrow(() -> new RuntimeException("Payment not found"));

        // update payment
        payment.setRazorpayPaymentId(paymentId);
        payment.setRazorpaySignature(signature);
        payment.setStatus("SUCCESS");
        paymentRepository.save(payment);

        // activate subscription
        Subscription subscription = payment.getSubscription();
        subscription.setStatus(SubscriptionStatus.ACTIVE);
        subscription.setCurrentPeriodStart(Instant.now());
        subscription.setCurrentPeriodEnd(Instant.now().plusSeconds(2592000)); // 30 days
        subscriptionRepository.save(subscription);

        // generate invoice (ASYNC)
        invoiceService.generateInvoice(payment);

        System.out.println("✅ INVOICE CREATED FOR USER = " + payment.getUser().getId());

        return true;
    }
}
