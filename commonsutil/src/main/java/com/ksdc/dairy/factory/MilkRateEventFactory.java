package com.ksdc.dairy.factory;

import org.springframework.stereotype.Component;

import com.ksdc.dairy.dto.MilkRateDTO;
import com.ksdc.dairy.events.MilkRateEvent;

@Component
public class MilkRateEventFactory implements EventFactory<MilkRateEvent, MilkRateDTO> {

    @Override
    public MilkRateEvent createEvent(MilkRateDTO dto) {
        return MilkRateEvent.builder()
                .fatPercentage(dto.getFatPercentage())
                .ratePerLiter(dto.getRatePerLiter())
                .shift(dto.getShift())
                .effectiveFrom(dto.getEffectiveFrom())
                .build();
    }
}
