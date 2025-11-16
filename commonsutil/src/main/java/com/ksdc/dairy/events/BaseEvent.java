package com.ksdc.dairy.events;

import java.io.Serializable;
import java.time.Instant;

import com.ksdc.dairy.enums.EventType;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

/**
 * Common base class for all Kafka events.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder   // ✅ use SuperBuilder instead of Builder
// @EqualsAndHashCode(callSuper = true) // ✅ ensures equals/hashCode include BaseEvent fields
public abstract class BaseEvent implements Serializable {

    private static final long serialVersionUID = 1L;

    private String eventId;
    private EventType eventType;
    private String timestamp;
    private String version;
    private Instant eventTime; 
}
