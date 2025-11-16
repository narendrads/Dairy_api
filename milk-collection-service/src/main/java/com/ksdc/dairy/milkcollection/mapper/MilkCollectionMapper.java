package com.ksdc.dairy.milkcollection.mapper;

import org.mapstruct.Mapper;

import com.ksdc.dairy.dto.MilkCollectionDTO;
import com.ksdc.dairy.milkcollection.entity.MilkCollection;

@Mapper(componentModel = "spring")
public interface MilkCollectionMapper {

    MilkCollection toEntity(MilkCollectionDTO dto);

    MilkCollectionDTO toDto(MilkCollection entity);

    // New helper to map DTO → Entity with calculated fields
    default MilkCollection toEntityWithCalculatedFields(MilkCollectionDTO dto, Long farmerId, double rate, double totalAmount) {
        MilkCollection entity = toEntity(dto);
        entity.setFarmerId(farmerId);
        entity.setRate(rate);
        entity.setTotalAmount(totalAmount);
        return entity;
    }
}
