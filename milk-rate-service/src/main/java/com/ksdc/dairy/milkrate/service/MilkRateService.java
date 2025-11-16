package com.ksdc.dairy.milkrate.service;

import java.util.List;

import com.ksdc.dairy.dto.MilkRateDTO;
import com.ksdc.dairy.events.MilkRateEvent;

public interface MilkRateService {

    /**
     * Calculates rate dynamically based on fat percentage.
     */
    Double calculateRate(Double fatPercentage);

    /**
     * Creates a MilkRate entity from DTO, saves it, 
     * creates a MilkRateEvent, and publishes it to Kafka.
     */
    MilkRateEvent createAndPublishRateEvent(MilkRateDTO dto);

    /**
     * Fetch all milk rates.
     */
    List<MilkRateDTO> getAllRates();

    /**
     * Fetch rate details by fat percentage.
     */
    MilkRateDTO getRateByFat(Double fatPercentage);
}
