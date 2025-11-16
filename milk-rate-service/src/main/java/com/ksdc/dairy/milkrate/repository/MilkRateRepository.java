package com.ksdc.dairy.milkrate.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ksdc.dairy.milkrate.entity.MilkRate;

public interface MilkRateRepository extends JpaRepository<MilkRate, Long> {
    Optional<MilkRate> findByFatPercentage(Double fatPercentage);
}
