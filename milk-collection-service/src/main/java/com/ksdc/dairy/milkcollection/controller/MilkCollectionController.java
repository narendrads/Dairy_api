package com.ksdc.dairy.milkcollection.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ksdc.dairy.dto.MilkCollectionDTO;
import com.ksdc.dairy.milkcollection.service.MilkCollectionService;

@RestController
@RequestMapping("/api/milk-entries")
@CrossOrigin
public class MilkCollectionController {

    private final MilkCollectionService milkCollectionService;

    public MilkCollectionController(MilkCollectionService milkCollectionService) {
        this.milkCollectionService = milkCollectionService;
    }

    // Add a new milk collection entry
    @PostMapping
    public MilkCollectionDTO addMilkEntry(@RequestBody MilkCollectionDTO dto) {
        return milkCollectionService.saveMilkEntry(dto);
    }

    // Get all entries for a specific farmer
    @GetMapping("/farmer/{farmerId}")
    public List<MilkCollectionDTO> getFarmerEntries(@PathVariable("farmerId") Long farmerId) {
        return milkCollectionService.getEntriesByFarmer(farmerId);
    }

    // Get all entries for a specific date (format: yyyy-MM-dd)
    @GetMapping("/date/{date}")
    public List<MilkCollectionDTO> getEntriesByDate(@PathVariable("date") String date) {
        LocalDate localDate = LocalDate.parse(date);
        return milkCollectionService.getEntriesByDate(localDate);
    }
}
