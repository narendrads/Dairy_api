package com.ksdc.dairy.milkcollection.publisher;

import java.util.concurrent.CompletableFuture;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducerService {

    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final String milkCollectionTopic;

    public KafkaProducerService(
            KafkaTemplate<String, Object> kafkaTemplate,
            @Value("${app.kafka.topics.milk-collections}") String milkCollectionTopic) {
        this.kafkaTemplate = kafkaTemplate;
        this.milkCollectionTopic = milkCollectionTopic;
    }

    /**
     * Send farmer-related events to Kafka
     */
    public CompletableFuture<SendResult<String, Object>> sendMilkCollectionMessage(Object payload) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                return kafkaTemplate.send(milkCollectionTopic, payload).get();
            } catch (Exception e) {
                throw new RuntimeException("Failed to send Kafka message", e);
            }
        });
    }
}
