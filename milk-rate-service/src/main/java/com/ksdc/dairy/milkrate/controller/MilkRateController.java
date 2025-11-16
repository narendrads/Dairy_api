package com.ksdc.dairy.milkrate.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ksdc.dairy.dto.MilkRateDTO;
import com.ksdc.dairy.events.MilkRateEvent;
import com.ksdc.dairy.milkrate.service.MilkRateService;

@RestController
@RequestMapping("/api/milk-rates")
public class MilkRateController {

    private final MilkRateService milkRateService;

    public MilkRateController(MilkRateService milkRateService) {
        this.milkRateService = milkRateService;
    }

    // 🔹 Add new milk rate and auto-publish Kafka event
    @PostMapping
    public ResponseEntity<MilkRateEvent> addMilkRate(@RequestBody MilkRateDTO dto) {
        // Service handles:
        // - converting DTO → entity (mapper)
        // - saving entity
        // - creating and publishing Kafka event
        MilkRateEvent event = milkRateService.createAndPublishRateEvent(dto);
        return ResponseEntity.ok(event);
    }

    // 🔹 Get all rates
    @GetMapping
    public ResponseEntity<List<MilkRateDTO>> getAllRates() {
        List<MilkRateDTO> rates = milkRateService.getAllRates();
        return ResponseEntity.ok(rates);
    }

    // 🔹 Get rate by fat percentage
    @GetMapping("/{fat}")
    public ResponseEntity<MilkRateDTO> getRateByFat(@PathVariable Double fat) {
        MilkRateDTO rate = milkRateService.getRateByFat(fat);
        return ResponseEntity.ok(rate);
    }
}
