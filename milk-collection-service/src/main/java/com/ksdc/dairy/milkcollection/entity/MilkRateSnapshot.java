package com.ksdc.dairy.milkcollection.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "milk_rate_snapshot")
public class MilkRateSnapshot {

    @Id
    private String eventId; // same as event ID from MilkRateEvent

    private Double fatPercentage;

    private Double ratePerLiter;

    private String effectiveFrom;  // auto-populated from event

    private String shift;          // AM / PM

    private String eventTime;      // ISO timestamp for traceability
}
