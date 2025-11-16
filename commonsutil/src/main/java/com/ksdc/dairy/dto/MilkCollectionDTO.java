package com.ksdc.dairy.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MilkCollectionDTO {
    private Long id;
    private Long farmerId;
    private LocalDate date;
    private String shift;
    private Double quantity;
    private Double fat;
    private Double rate;
    private Double totalAmount;
    private String effectiveFrom;
}
