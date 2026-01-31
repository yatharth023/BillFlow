package com.billflow.service;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import com.billflow.model.User;

@Service
public class NotificationService {

    @Async
    public void sendEmail(String toInfo, String subject, String body) {
        // Mock email sending
        System.out.println("---- MOCK EMAIL ----");
        System.out.println("To: " + toInfo);
        System.out.println("Subject: " + subject);
        System.out.println("Body: " + body);
        System.out.println("--------------------");
    }
}
