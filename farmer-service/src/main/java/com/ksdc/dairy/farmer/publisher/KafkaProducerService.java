package com.ksdc.dairy.farmer.publisher;

import java.util.concurrent.CompletableFuture;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducerService {

    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final String farmersTopic;

    public KafkaProducerService(
            KafkaTemplate<String, Object> kafkaTemplate,
            @Value("${app.kafka.topics.farmers}") String farmersTopic) {
        this.kafkaTemplate = kafkaTemplate;
        this.farmersTopic = farmersTopic;
    }

    /**
     * Send farmer-related events to Kafka
     */
    public CompletableFuture<SendResult<String, Object>> sendFarmerMessage(Object payload) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                return kafkaTemplate.send(farmersTopic, payload).get();
            } catch (Exception e) {
                throw new RuntimeException("Failed to send Kafka message", e);
            }
        });
    }
}
