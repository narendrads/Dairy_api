package com.ksdc.dairy.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MilkRateDTO {
    private Long id;
    private Double fatPercentage;
    private Double ratePerLiter;
    private String shift;          // AM / PM
    private String effectiveFrom;  // ISO date
}
