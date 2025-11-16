package com.ksdc.dairy.milkrate.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "milk_rates")
public class MilkRate {

	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @Column(nullable = false, unique = true)
	    private Double fatPercentage;   // Fat percentage

	    @Column(nullable = false)
	    private Double ratePerLiter;    // ₹ per litre

	    private String shift;           // Optional: AM / PM
	    
	    private String effectiveFrom;   // ISO-8601 date string
}
