package com.ksdc.dairy.farmer.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ksdc.dairy.farmer.entity.Farmer;

public interface FarmerRepository extends JpaRepository<Farmer, Long> {
}
