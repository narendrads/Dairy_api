package com.ksdc.dairy.milkcollection.publisher;

import org.springframework.stereotype.Service;

import com.ksdc.dairy.events.EventPublisher;

@Service
public class KafkaEventPublisherAdapter implements EventPublisher {

    private final KafkaEventPublisher kafkaEventPublisher;

    public KafkaEventPublisherAdapter(KafkaEventPublisher kafkaEventPublisher) {
        this.kafkaEventPublisher = kafkaEventPublisher;
    }

    @Override
    public void publish(Object event, String eventType) {
        kafkaEventPublisher.publishMilkCollectionEvent(event); // Or map eventType if needed
    }
}
