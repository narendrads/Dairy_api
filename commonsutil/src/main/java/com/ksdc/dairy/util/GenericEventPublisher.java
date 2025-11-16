package com.ksdc.dairy.util;

import java.time.Instant;
import java.util.UUID;

import org.springframework.stereotype.Component;

import com.ksdc.dairy.enums.EventType;
import com.ksdc.dairy.events.BaseEvent;
import com.ksdc.dairy.events.EventPublisher;

@Component
public class GenericEventPublisher {

    private final EventPublisher eventPublisher; // Interface

    public GenericEventPublisher(EventPublisher eventPublisher) {
        this.eventPublisher = eventPublisher;
    }

    public <T extends BaseEvent> void publishEvent(T event, EventType eventType) {
        // Enrich event metadata
        event.setEventId(UUID.randomUUID().toString());
        event.setEventType(eventType);
        event.setTimestamp(Instant.now().toString());
        event.setVersion("1.0");

        // Publish via interface
        eventPublisher.publish(event, eventType.name());
    }
}
