package com.ksdc.dairy.milkcollection.consumer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ksdc.dairy.events.MilkRateEvent;
import com.ksdc.dairy.milkcollection.entity.MilkRateSnapshot;
import com.ksdc.dairy.milkcollection.repository.MilkRateSnapshotRepository;

@Service
@Transactional
public class MilkRateEventConsumer {

    private static final Logger log = LoggerFactory.getLogger(MilkRateEventConsumer.class);

    private final MilkRateSnapshotRepository milkRateSnapshotRepository;

    public MilkRateEventConsumer(MilkRateSnapshotRepository milkRateSnapshotRepository) {
        this.milkRateSnapshotRepository = milkRateSnapshotRepository;
    }

    @KafkaListener(topics = "${app.kafka.topics.milk-rates}", groupId = "milk-collection-consumers")
    public void consumeMilkRateEvent(MilkRateEvent milkRateEvent) {
        log.info("🐄 Received MilkRateEvent: {}", milkRateEvent);

        // 🧾 Map event to snapshot entity
        MilkRateSnapshot snapshot = new MilkRateSnapshot();
        snapshot.setFatPercentage(milkRateEvent.getFatPercentage());
        snapshot.setRatePerLiter(milkRateEvent.getRatePerLiter());
        snapshot.setEffectiveFrom(milkRateEvent.getEffectiveFrom());
        snapshot.setShift(milkRateEvent.getShift());
        snapshot.setEventId(milkRateEvent.getEventId());
        snapshot.setEventTime(milkRateEvent.getEventTime() != null ? milkRateEvent.getEventTime().toString() : null);

        // 💾 Save to DB
        milkRateSnapshotRepository.save(snapshot);

        log.info("✅ Milk rate snapshot saved successfully for fat {}% → ₹{}/L", 
                 milkRateEvent.getFatPercentage(), milkRateEvent.getRatePerLiter());
    }
}
