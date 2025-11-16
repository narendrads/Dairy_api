package com.ksdc.dairy.farmer.service;

import java.util.List;
import com.ksdc.dairy.dto.FarmerDTO;

public interface FarmerService {
    FarmerDTO saveFarmer(FarmerDTO farmerDTO);    // Create
    FarmerDTO updateFarmer(FarmerDTO farmerDTO);  // Update
    List<FarmerDTO> getAllFarmers();             // Read all
    FarmerDTO getFarmerById(Long id);            // Read by ID
    void deleteFarmer(Long id);                  // Delete
}
