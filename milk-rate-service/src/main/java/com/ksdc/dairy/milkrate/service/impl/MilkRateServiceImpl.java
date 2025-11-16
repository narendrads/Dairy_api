package com.ksdc.dairy.milkrate.service.impl;

import java.time.Instant;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.ksdc.dairy.dto.MilkRateDTO;
import com.ksdc.dairy.enums.EventType;
import com.ksdc.dairy.events.MilkRateEvent;
import com.ksdc.dairy.milkrate.entity.MilkRate;
import com.ksdc.dairy.milkrate.mapper.MilkRateMapper;
import com.ksdc.dairy.milkrate.publisher.KafkaEventPublisherAdapter;
import com.ksdc.dairy.milkrate.repository.MilkRateRepository;
import com.ksdc.dairy.milkrate.service.MilkRateService;

@Service
public class MilkRateServiceImpl implements MilkRateService {

    private static final Logger logger = LoggerFactory.getLogger(MilkRateServiceImpl.class);

    private final MilkRateRepository milkRateRepository;
    private final MilkRateMapper milkRateMapper;
    private final KafkaEventPublisherAdapter eventPublisher;

    public MilkRateServiceImpl(
            MilkRateRepository milkRateRepository,
            MilkRateMapper milkRateMapper,
            KafkaEventPublisherAdapter eventPublisher) {
        this.milkRateRepository = milkRateRepository;
        this.milkRateMapper = milkRateMapper;
        this.eventPublisher = eventPublisher;
    }

    @Override
    public Double calculateRate(Double fatPercentage) {
        // Simple base formula — can be customized per dairy logic
        return fatPercentage * 10.0;
    }

    @Override
    public MilkRateEvent createAndPublishRateEvent(MilkRateDTO dto) {
        logger.info("🚀 Creating & publishing MilkRateEvent for fat={}%", dto.getFatPercentage());

        // 🧮 If rate is not provided, calculate dynamically
        if (dto.getRatePerLiter() == null) {
            dto.setRatePerLiter(calculateRate(dto.getFatPercentage()));
        }

        // 🧭 Convert DTO → Entity and persist
        MilkRate entity = milkRateMapper.toEntity(dto);
        MilkRate savedEntity = milkRateRepository.save(entity);

        // 🔁 Convert saved Entity → DTO
        MilkRateDTO savedDto = milkRateMapper.toDto(savedEntity);

        // 🎯 Construct a fully enriched event
        MilkRateEvent event = MilkRateEvent.builder()
                .eventId(UUID.randomUUID().toString())
                .eventType(EventType.CREATED)
                .timestamp(Instant.now().toString()) // ✅ FIXED: Convert to String
                .version("v1")
                .eventTime(Instant.now())
                .fatPercentage(savedDto.getFatPercentage())
                .ratePerLiter(savedDto.getRatePerLiter())
                .effectiveFrom(savedDto.getEffectiveFrom())
                .shift(savedDto.getShift())
                .build();

        // 📤 Publish event to Kafka
        eventPublisher.publish(event, "MilkRateEvent");
        logger.info("✅ MilkRateEvent published successfully: {}", event);

        return event;
    }


    @Override
    public List<MilkRateDTO> getAllRates() {
        return milkRateRepository.findAll().stream()
                .map(milkRateMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public MilkRateDTO getRateByFat(Double fatPercentage) {
        MilkRate entity = milkRateRepository.findByFatPercentage(fatPercentage)
                .orElseThrow(() -> new RuntimeException("Rate not found for fat: " + fatPercentage));
        return milkRateMapper.toDto(entity);
    }
}
