package com.example.userservice.metrics;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.stereotype.Component;

@Component
public class UserMetrics {

    private final Counter userCreatedCounter;
    private final Counter userDeletedCounter;

    public UserMetrics(MeterRegistry meterRegistry) {
        this.userCreatedCounter = Counter.builder("users.created")
                .description("Number of users created")
                .register(meterRegistry);

        this.userDeletedCounter = Counter.builder("users.deleted")
                .description("Number of users deleted")
                .register(meterRegistry);
    }

    public void incrementUserCreated() {
        userCreatedCounter.increment();
    }

    public void incrementUserDeleted() {
        userDeletedCounter.increment();
    }
}