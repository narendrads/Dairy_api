package com.ksdc.dairy.events;

import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class MilkRateEvent extends BaseEvent implements Serializable {
	
	private Double fatPercentage;           // Fat percentage
    private Double ratePerLiter;          // Rate per litre
    private String effectiveFrom; // ISO-8601 date (optional)
    private String shift; 
}
