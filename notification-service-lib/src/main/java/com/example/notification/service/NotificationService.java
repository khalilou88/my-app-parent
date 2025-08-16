package com.example.notification.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    private static final Logger logger = LoggerFactory.getLogger(NotificationService.class);

    public void sendNotification(String recipient, String subject, String message) {
        logger.info("Sending notification to: {} with subject: {}", recipient, subject);
        // Implement actual notification logic here
        // This could be email, SMS, push notification, etc.
    }

    public void sendWelcomeEmail(String email, String firstName) {
        String subject = "Welcome!";
        String message = String.format("Hello %s, welcome to our application!", firstName);
        sendNotification(email, subject, message);
    }
}