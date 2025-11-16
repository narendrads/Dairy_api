package com.ksdc.dairy.milkcollection.kafka;

import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.ksdc.dairy.events.FarmerEvent;
import com.ksdc.dairy.milkcollection.entity.FarmerSnapshot;
import com.ksdc.dairy.milkcollection.repository.FarmerSnapshotRepository;

@Component
public class FarmerEventListener {

    private static final Logger logger = LoggerFactory.getLogger(FarmerEventListener.class);

    private final FarmerSnapshotRepository snapshotRepository;

    public FarmerEventListener(FarmerSnapshotRepository snapshotRepository) {
        this.snapshotRepository = snapshotRepository;
    }

    @KafkaListener(
        topics = "${app.kafka.topics.farmers}",
        groupId = "${spring.kafka.consumer.group-id}"
    )
    public void handleFarmerEvent(FarmerEvent event) {
        if (event == null) {
            logger.warn("Received null FarmerEvent");
            return;
        }

        logger.info("📩 Received FarmerEvent: farmerId={}, eventType={}",
                event.getFarmerId(), event.getEventType());

        try {
            switch (event.getEventType()) {
                case CREATED -> handleFarmerCreated(event);
                case UPDATED -> handleFarmerUpdated(event);
                case DELETED -> handleFarmerDeleted(event);
                default -> logger.warn("Unknown event type: {}", event.getEventType());
            }
        } catch (Exception e) {
            logger.error("❌ Failed to process FarmerEvent: {}", e.getMessage(), e);
        }
    }

    private void handleFarmerCreated(FarmerEvent event) {
        logger.info("✅ Farmer created: {}", event);

        FarmerSnapshot snapshot = FarmerSnapshot.builder()
                .id(event.getFarmerId())
                .name(event.getName())
                .village(event.getVillage())
                .mobile(event.getMobile())
                .farmerCode(event.getFarmerCode())
                .active(true)
                .build();

        snapshotRepository.save(snapshot);
    }

    private void handleFarmerUpdated(FarmerEvent event) {
        logger.info("🔄 Farmer updated: {}", event);

        Optional<FarmerSnapshot> optionalSnapshot = snapshotRepository.findById(event.getFarmerId());
        if (optionalSnapshot.isPresent()) {
            FarmerSnapshot snapshot = optionalSnapshot.get();
            snapshot.setName(event.getName());
            snapshot.setVillage(event.getVillage());
            snapshot.setMobile(event.getMobile());
            snapshot.setFarmerCode(event.getFarmerCode());
            snapshot.setActive(true);
            snapshotRepository.save(snapshot);
        } else {
            logger.warn("FarmerSnapshot not found for update: {}", event.getFarmerId());
        }
    }

    private void handleFarmerDeleted(FarmerEvent event) {
        logger.info("🗑️ Farmer deleted: {}", event);

        snapshotRepository.findById(event.getFarmerId()).ifPresent(snapshot -> {
            snapshot.setActive(false); // soft delete
            snapshotRepository.save(snapshot);
        });
    }
}
