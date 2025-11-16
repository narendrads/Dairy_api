package com.ksdc.dairy.events;

public interface EventPublisher {
    void publish(Object event, String eventType);
}