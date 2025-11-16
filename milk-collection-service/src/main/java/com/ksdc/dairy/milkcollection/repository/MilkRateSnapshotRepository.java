package com.ksdc.dairy.milkcollection.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ksdc.dairy.milkcollection.entity.MilkRateSnapshot;

public interface MilkRateSnapshotRepository extends JpaRepository<MilkRateSnapshot, Long> {
    Optional<MilkRateSnapshot> findTopByShiftOrderByEffectiveFromDesc(String shift);
}
