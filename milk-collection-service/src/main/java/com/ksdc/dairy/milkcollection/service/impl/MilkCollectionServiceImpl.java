package com.ksdc.dairy.milkcollection.service.impl;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ksdc.dairy.dto.MilkCollectionDTO;
import com.ksdc.dairy.enums.EventType;
import com.ksdc.dairy.events.MilkCollectionEvent;
import com.ksdc.dairy.factory.MilkCollectionEventFactory;
import com.ksdc.dairy.milkcollection.entity.FarmerSnapshot;
import com.ksdc.dairy.milkcollection.entity.MilkCollection;
import com.ksdc.dairy.milkcollection.entity.MilkRateSnapshot;
import com.ksdc.dairy.milkcollection.mapper.MilkCollectionMapper;
import com.ksdc.dairy.milkcollection.repository.FarmerSnapshotRepository;
import com.ksdc.dairy.milkcollection.repository.MilkCollectionRepository;
import com.ksdc.dairy.milkcollection.repository.MilkRateSnapshotRepository;
import com.ksdc.dairy.milkcollection.service.MilkCollectionService;
import com.ksdc.dairy.util.GenericEventPublisher;

@Service
@Transactional
public class MilkCollectionServiceImpl implements MilkCollectionService {

    private final MilkCollectionRepository milkCollectionRepository;
    private final FarmerSnapshotRepository farmerSnapshotRepository;
    private final MilkRateSnapshotRepository milkRateSnapshotRepository;
    private final MilkCollectionMapper milkCollectionMapper;
    private final GenericEventPublisher eventPublisher;
    private final MilkCollectionEventFactory milkCollectionEventFactory;

    public MilkCollectionServiceImpl(
            MilkCollectionRepository milkCollectionRepository,
            FarmerSnapshotRepository farmerSnapshotRepository,
            MilkRateSnapshotRepository milkRateSnapshotRepository,
            MilkCollectionMapper milkCollectionMapper,
            GenericEventPublisher eventPublisher,
            MilkCollectionEventFactory milkCollectionEventFactory) {
        this.milkCollectionRepository = milkCollectionRepository;
        this.farmerSnapshotRepository = farmerSnapshotRepository;
        this.milkRateSnapshotRepository = milkRateSnapshotRepository;
        this.milkCollectionMapper = milkCollectionMapper;
        this.eventPublisher = eventPublisher;
        this.milkCollectionEventFactory = milkCollectionEventFactory;
    }

    @Override
    public MilkCollectionDTO saveMilkEntry(MilkCollectionDTO dto) {
        // ✅ Validate farmer
        FarmerSnapshot farmer = farmerSnapshotRepository.findByIdAndActiveTrue(dto.getFarmerId())
                .orElseThrow(() -> new RuntimeException("Farmer not found or inactive with ID: " + dto.getFarmerId()));

        // 🌅 Determine current shift dynamically
        String shift = LocalTime.now().getHour() < 12 ? "AM" : "PM";

        // 🔍 Fetch latest rate dynamically from MilkRateSnapshot
        MilkRateSnapshot latestRate = milkRateSnapshotRepository
                .findTopByShiftOrderByEffectiveFromDesc(shift)
                .orElse(null);

        double rate = (latestRate != null) ? latestRate.getRatePerLiter() : 50.0; // default fallback
        double totalAmount = dto.getQuantity() * rate;

        // 🧩 Map DTO → Entity with calculated fields
        MilkCollection milkCollection = milkCollectionMapper
                .toEntityWithCalculatedFields(dto, farmer.getId(), rate, totalAmount);

        // 💾 Save record
        MilkCollection saved = milkCollectionRepository.save(milkCollection);

        // 🔁 Convert Entity → DTO
        MilkCollectionDTO savedDto = milkCollectionMapper.toDto(saved);

        // 🧱 Build and publish event
        MilkCollectionEvent event = milkCollectionEventFactory.createEvent(savedDto);
        eventPublisher.publishEvent(event, EventType.CREATED);

        return savedDto;
    }

    @Override
    public List<MilkCollectionDTO> getEntriesByFarmer(Long farmerId) {
        return milkCollectionRepository.findByFarmerId(farmerId)
                .stream()
                .map(milkCollectionMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<MilkCollectionDTO> getEntriesByDate(LocalDate date) {
        return milkCollectionRepository.findByDate(date)
                .stream()
                .map(milkCollectionMapper::toDto)
                .collect(Collectors.toList());
    }

	@Override
	public MilkCollectionDTO saveMilkEntryWithDynamicRate(MilkCollectionDTO dto) {
		// TODO Auto-generated method stub
		return null;
	}
}
