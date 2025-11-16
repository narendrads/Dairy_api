package com.ksdc.dairy.milkcollection.service;

import java.time.LocalDate;
import java.util.List;

import com.ksdc.dairy.dto.MilkCollectionDTO;

public interface MilkCollectionService {
    MilkCollectionDTO saveMilkEntry(MilkCollectionDTO dto);
    List<MilkCollectionDTO> getEntriesByFarmer(Long farmerId);
    List<MilkCollectionDTO> getEntriesByDate(LocalDate date);
    MilkCollectionDTO saveMilkEntryWithDynamicRate(MilkCollectionDTO dto);
}
