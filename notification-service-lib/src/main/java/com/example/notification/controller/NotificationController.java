package com.example.notification.controller;

import com.example.notification.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    private final NotificationService notificationService;

    @Autowired
    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @PostMapping("/send")
    public ResponseEntity<String> sendNotification(@RequestBody Map<String, String> request) {
        String recipient = request.get("recipient");
        String subject = request.get("subject");
        String message = request.get("message");

        notificationService.sendNotification(recipient, subject, message);
        return ResponseEntity.ok("Notification sent successfully");
    }

    @PostMapping("/welcome")
    public ResponseEntity<String> sendWelcomeEmail(@RequestBody Map<String, String> request) {
        String email = request.get("email");
        String firstName = request.get("firstName");

        notificationService.sendWelcomeEmail(email, firstName);
        return ResponseEntity.ok("Welcome email sent successfully");
    }
}