package com.ksdc.dairy.farmer.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.ksdc.dairy.dto.FarmerDTO;
import com.ksdc.dairy.enums.EventType;
import com.ksdc.dairy.events.FarmerEvent;
import com.ksdc.dairy.factory.FarmerEventFactory;
import com.ksdc.dairy.farmer.entity.Farmer;
import com.ksdc.dairy.farmer.mapper.FarmerMapper;
import com.ksdc.dairy.farmer.repository.FarmerRepository;
import com.ksdc.dairy.farmer.service.FarmerService;
import com.ksdc.dairy.util.GenericEventPublisher;

@Service
@Transactional
public class FarmerServiceImpl implements FarmerService {

    private static final Logger logger = LoggerFactory.getLogger(FarmerServiceImpl.class);

    private final FarmerRepository farmerRepository;
    private final FarmerMapper farmerMapper;
    private final GenericEventPublisher eventPublisher;
    private final FarmerEventFactory farmerEventFactory;

    public FarmerServiceImpl(FarmerRepository farmerRepository,
                             FarmerMapper farmerMapper,
                             GenericEventPublisher eventPublisher,
                             FarmerEventFactory farmerEventFactory) {
        this.farmerRepository = farmerRepository;
        this.farmerMapper = farmerMapper;
        this.eventPublisher = eventPublisher;
        this.farmerEventFactory = farmerEventFactory;
    }

    @Override
    public FarmerDTO saveFarmer(FarmerDTO farmerDTO) {
        Farmer farmer = farmerMapper.toEntity(farmerDTO);
        Farmer savedFarmer = farmerRepository.save(farmer);
        FarmerDTO savedDto = farmerMapper.toDto(savedFarmer);

        // Publish CREATED event
        FarmerEvent event = farmerEventFactory.createEvent(savedDto);
        eventPublisher.publishEvent(event, EventType.CREATED);

        logger.info("Registered farmer and published event id={}", event.getEventId());
        return savedDto;
    }

    @Override
    public FarmerDTO updateFarmer(FarmerDTO farmerDTO) {
        Farmer existingFarmer = farmerRepository.findById(farmerDTO.getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Farmer not found"));

        // Update fields
        existingFarmer.setName(farmerDTO.getName());
        existingFarmer.setVillage(farmerDTO.getVillage());
        existingFarmer.setMobile(farmerDTO.getMobile());
        existingFarmer.setFarmerCode(farmerDTO.getFarmerCode());

        Farmer updatedFarmer = farmerRepository.save(existingFarmer);
        FarmerDTO updatedDto = farmerMapper.toDto(updatedFarmer);

        // Publish UPDATED event
        FarmerEvent event = farmerEventFactory.createUpdateEvent(updatedDto);
        eventPublisher.publishEvent(event, EventType.UPDATED);

        logger.info("Updated farmer and published event id={}", event.getEventId());
        return updatedDto;
    }

    @Override
    public List<FarmerDTO> getAllFarmers() {
        return farmerRepository.findAll()
                .stream()
                .map(farmerMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public FarmerDTO getFarmerById(Long id) {
        Farmer farmer = farmerRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Farmer not found"));
        return farmerMapper.toDto(farmer);
    }

    @Override
    public void deleteFarmer(Long id) {
        Farmer existingFarmer = farmerRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Farmer not found"));

        farmerRepository.deleteById(id);

        // Publish DELETED event
        FarmerEvent event = farmerEventFactory.createDeleteEvent(farmerMapper.toDto(existingFarmer));
        eventPublisher.publishEvent(event, EventType.DELETED);

        logger.info("Deleted farmer and published event id={}", event.getEventId());
    }
}
