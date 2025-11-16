package com.ksdc.dairy.milkcollection.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ksdc.dairy.milkcollection.entity.MilkCollection;

public interface MilkCollectionRepository extends JpaRepository<MilkCollection, Long> {
    List<MilkCollection> findByFarmerId(Long farmerId);
    List<MilkCollection> findByDate(LocalDate date);
    List<MilkCollection> findByFarmerIdAndDateBetween(Long farmerId, LocalDate start, LocalDate end);
}
