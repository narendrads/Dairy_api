package com.ksdc.dairy.milkrate.mapper;

import org.mapstruct.Mapper;

import com.ksdc.dairy.events.MilkRateEvent;
import com.ksdc.dairy.milkrate.entity.MilkRate;

@Mapper(componentModel = "spring")
public interface MilkRateEventMapper {
    MilkRateEvent toEvent(MilkRate entity);
}