package com.ksdc.dairy.farmer.mapper;

import org.mapstruct.Mapper;

import com.ksdc.dairy.dto.FarmerDTO;
import com.ksdc.dairy.farmer.entity.Farmer;

@Mapper(componentModel = "spring")
public interface FarmerMapper {

    FarmerDTO toDto(Farmer farmer);
    Farmer toEntity(FarmerDTO dto);
}
