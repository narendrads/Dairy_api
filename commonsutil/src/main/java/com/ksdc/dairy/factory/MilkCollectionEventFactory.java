package com.ksdc.dairy.factory;

import com.ksdc.dairy.dto.MilkCollectionDTO;
import com.ksdc.dairy.events.MilkCollectionEvent;
import com.ksdc.dairy.factory.EventFactory;
import org.springframework.stereotype.Component;

@Component
public class MilkCollectionEventFactory implements EventFactory<MilkCollectionEvent, MilkCollectionDTO> {

    @Override
    public MilkCollectionEvent createEvent(MilkCollectionDTO dto) {
        return MilkCollectionEvent.builder()
                .farmerId(dto.getFarmerId())
                .quantity(dto.getQuantity())
                .fat(dto.getFat())
                .rate(dto.getRate())
                .totalAmount(dto.getTotalAmount())
                .shift(dto.getShift())
                .effectiveFrom(dto.getEffectiveFrom())
                .build();
    }
}
