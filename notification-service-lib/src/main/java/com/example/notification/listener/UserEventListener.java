package com.example.notification.listener;

import com.example.notification.service.NotificationService;
import com.example.userservice.event.UserCreatedEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
public class UserEventListener {

    private final NotificationService notificationService;

    @Autowired
    public UserEventListener(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @EventListener
    @Async
    public void handleUserCreated(UserCreatedEvent event) {
        notificationService.sendWelcomeEmail(event.getEmail(), event.getFirstName());
    }
}