package com.example.userservice.event;

import org.springframework.context.ApplicationEvent;

public class UserCreatedEvent extends ApplicationEvent {
    private final String email;
    private final String firstName;

    public UserCreatedEvent(Object source, String email, String firstName) {
        super(source);
        this.email = email;
        this.firstName = firstName;
    }

    public String getEmail() { return email; }
    public String getFirstName() { return firstName; }
}