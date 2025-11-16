package com.ksdc.dairy.factory;

import java.time.Instant;

import org.springframework.stereotype.Component;

import com.ksdc.dairy.dto.FarmerDTO;
import com.ksdc.dairy.enums.EventType;
import com.ksdc.dairy.events.FarmerEvent;

@Component
public class FarmerEventFactory implements EventFactory<FarmerEvent, FarmerDTO> {

    @Override
    public FarmerEvent createEvent(FarmerDTO dto) {
        return FarmerEvent.builder()
                .farmerId(dto.getId())
                .name(dto.getName())
                .village(dto.getVillage())
                .mobile(dto.getMobile())
                .farmerCode(dto.getFarmerCode())
                .eventType(EventType.CREATED)  // ✅ default (can override in update/delete)
                .eventTime(Instant.now())
                .build();
    }

    public FarmerEvent createUpdateEvent(FarmerDTO dto) {
        FarmerEvent event = createEvent(dto);
        event.setEventType(EventType.UPDATED);
        return event;
    }

    public FarmerEvent createDeleteEvent(FarmerDTO dto) {
        FarmerEvent event = createEvent(dto);
        event.setEventType(EventType.DELETED);
        return event;
    }
}
