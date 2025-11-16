package com.ksdc.dairy.farmer.mapper;

import org.mapstruct.Mapper;

import com.ksdc.dairy.events.FarmerEvent;
import com.ksdc.dairy.farmer.entity.Farmer;

@Mapper(componentModel = "spring")
public interface FarmerEventMapper {
    FarmerEvent toEvent(Farmer farmer);
}
