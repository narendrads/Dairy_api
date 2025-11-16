package com.ksdc.dairy.milkrate.publisher;

import java.util.concurrent.CompletableFuture;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducerService {

    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final String milkratesTopic;

    public KafkaProducerService(
            KafkaTemplate<String, Object> kafkaTemplate,
            @Value("${app.kafka.topics.milk_rates}") String milkratesTopic) {
        this.kafkaTemplate = kafkaTemplate;
        this.milkratesTopic = milkratesTopic;
    }

    /**
     * Send MilkRate-related events to Kafka
     */
    public CompletableFuture<SendResult<String, Object>> sendMilkrateMessage(Object payload) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                return kafkaTemplate.send(milkratesTopic, payload).get();
            } catch (Exception e) {
                throw new RuntimeException("Failed to send Kafka message", e);
            }
        });
    }
}
