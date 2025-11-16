package com.ksdc.dairy.milkrate.mapper;

import java.time.LocalDate;
import java.time.LocalTime;

import org.mapstruct.Mapper;

import com.ksdc.dairy.dto.MilkRateDTO;
import com.ksdc.dairy.milkrate.entity.MilkRate;

@Mapper(componentModel = "spring")
public interface MilkRateMapper {

    default MilkRate toEntity(MilkRateDTO dto) {
        MilkRate entity = new MilkRate();
        entity.setFatPercentage(dto.getFatPercentage());
        entity.setRatePerLiter(dto.getRatePerLiter());

        // 🕒 Set current date automatically
        entity.setEffectiveFrom(LocalDate.now().toString());

        // 🌅 Automatically determine shift (AM/PM)
        int hour = LocalTime.now().getHour();
        entity.setShift(hour < 12 ? "AM" : "PM");

        return entity;
    }

    default MilkRateDTO toDto(MilkRate entity) {
        return MilkRateDTO.builder()
                .fatPercentage(entity.getFatPercentage())
                .ratePerLiter(entity.getRatePerLiter())
                .shift(entity.getShift())
                .effectiveFrom(entity.getEffectiveFrom())
                .build();
    }

    // Optional utility method if you want to construct a DTO directly
    default MilkRateDTO toDto(Double fatPercentage, Double ratePerLiter, String shift) {
        return MilkRateDTO.builder()
                .fatPercentage(fatPercentage)
                .ratePerLiter(ratePerLiter)
                .shift(shift)
                .effectiveFrom(LocalDate.now().toString())
                .build();
    }
}
