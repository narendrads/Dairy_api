package com.ksdc.dairy.farmer.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ksdc.dairy.dto.FarmerDTO;
import com.ksdc.dairy.farmer.service.FarmerService;

@RestController
@RequestMapping("/api/farmers")
@CrossOrigin(origins = "*")
public class FarmerController {

    private final FarmerService farmerService;

    public FarmerController(FarmerService farmerService) {
        this.farmerService = farmerService;
    }

    @PostMapping
    public ResponseEntity<FarmerDTO> register(@RequestBody FarmerDTO farmerDTO) {
        FarmerDTO saved = farmerService.saveFarmer(farmerDTO);
        return ResponseEntity.ok(saved);
    }

    @GetMapping
    public List<FarmerDTO> getAllFarmers() {
        return farmerService.getAllFarmers();
    }

    @GetMapping("/{id}")
    public FarmerDTO getFarmer(@PathVariable("id") Long id) {
        return farmerService.getFarmerById(id);
    }


    @DeleteMapping("/{id}")
    public void deleteFarmer(@PathVariable Long id) {
        farmerService.deleteFarmer(id);
    }
}
