package com.ksdc.dairy.milkcollection.mapper;

import org.mapstruct.Mapper;

import com.ksdc.dairy.events.MilkCollectionEvent;
import com.ksdc.dairy.milkcollection.entity.MilkCollection;

@Mapper(componentModel = "spring")
public interface MilkCollectionEventMapper {
    MilkCollectionEvent toEvent(MilkCollection entity);
}
