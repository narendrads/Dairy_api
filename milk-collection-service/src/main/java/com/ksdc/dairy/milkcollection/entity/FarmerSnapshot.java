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
@Table(name = "farmer_snapshot")
public class FarmerSnapshot {

    @Id
    private Long id; // same as farmerId in event

    private String name;
    private String village;
    private String mobile;
    private String farmerCode;

    private boolean active = true; // mark deleted farmers as inactive
}
