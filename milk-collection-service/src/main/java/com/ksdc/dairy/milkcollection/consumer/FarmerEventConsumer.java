package com.ksdc.dairy.milkcollection.consumer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ksdc.dairy.events.FarmerEvent;
import com.ksdc.dairy.milkcollection.entity.FarmerSnapshot;
import com.ksdc.dairy.milkcollection.repository.FarmerSnapshotRepository;

@Service
@Transactional
public class FarmerEventConsumer {

    private static final Logger log = LoggerFactory.getLogger(FarmerEventConsumer.class);

    private final FarmerSnapshotRepository farmerSnapshotRepository;

    public FarmerEventConsumer(FarmerSnapshotRepository farmerSnapshotRepository) {
        this.farmerSnapshotRepository = farmerSnapshotRepository;
    }

    @KafkaListener(topics = "${app.kafka.topics.farmers}", groupId = "milk-collection-consumers")
    public void consumeFarmerEvent(FarmerEvent farmerEvent) {
        log.info("✅ Received FarmerEvent: {}", farmerEvent);

        // map event to snapshot
        FarmerSnapshot snapshot = new FarmerSnapshot();
        snapshot.setId(farmerEvent.getFarmerId());
        snapshot.setName(farmerEvent.getName());
        snapshot.setVillage(farmerEvent.getVillage());
        snapshot.setMobile(farmerEvent.getMobile());
        snapshot.setFarmerCode(farmerEvent.getFarmerCode());
        snapshot.setActive(true);

        farmerSnapshotRepository.save(snapshot);
        log.info("✅ Farmer snapshot saved: {}", snapshot.getId());
    }
}
