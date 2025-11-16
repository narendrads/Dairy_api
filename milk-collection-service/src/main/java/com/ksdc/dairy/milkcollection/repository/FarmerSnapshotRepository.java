package com.ksdc.dairy.milkcollection.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ksdc.dairy.milkcollection.entity.FarmerSnapshot;

public interface FarmerSnapshotRepository extends JpaRepository<FarmerSnapshot, Long> {
    Optional<FarmerSnapshot> findByIdAndActiveTrue(Long id);
}
