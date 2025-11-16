package com.ksdc.dairy.milkcollection.publisher;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

import org.apache.kafka.clients.producer.RecordMetadata;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;

@Service
public class KafkaEventPublisher {

    private static final Logger logger = LoggerFactory.getLogger(KafkaEventPublisher.class);
    private final KafkaProducerService producerService;

    private final Executor callbackExecutor = Executors.newFixedThreadPool(4);

    public KafkaEventPublisher(KafkaProducerService producerService) {
        this.producerService = producerService;
    }

    /**
     * Publish farmer-specific event
     */
    public void publishMilkCollectionEvent(Object event) {
        if (TransactionSynchronizationManager.isSynchronizationActive()) {
            TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronization() {
                @Override
                public void afterCommit() {
                    asyncSend(event, 2); // retry up to 2 times
                }
            });
        } else {
            asyncSend(event, 2);
        }
    }

    private void asyncSend(Object event, int retriesLeft) {
        CompletableFuture<SendResult<String, Object>> future = producerService.sendMilkCollectionMessage(event);

        future.thenApplyAsync(result -> {
                    logSuccess(result, event);
                    return result;
                }, callbackExecutor)
                .exceptionally(ex -> {
                    logFailure(ex, event, retriesLeft);
                    if (retriesLeft > 0) {
                        asyncSend(event, retriesLeft - 1);
                    }
                    return null;
                });
    }

    private void logSuccess(SendResult<String, Object> result, Object event) {
        RecordMetadata metadata = result.getRecordMetadata();
        logger.info("✅ Milk-collection event published: topic={}, partition={}, offset={}, payloadType={}",
                metadata.topic(), metadata.partition(), metadata.offset(), event.getClass().getSimpleName());
    }

    private void logFailure(Throwable ex, Object event, int retriesLeft) {
        logger.error("❌ Kafka publish failed for Milk-collection event: {} | Retries left={} | payloadType={}",
                ex.getMessage(), retriesLeft, event.getClass().getSimpleName());
    }
}
