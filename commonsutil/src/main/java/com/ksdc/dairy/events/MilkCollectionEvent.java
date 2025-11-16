package com.ksdc.dairy.events;

import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MilkCollectionEvent extends BaseEvent implements Serializable {   
    private Long farmerId;
    private Double quantity;
    private Double fat;
    private Double rate;
    private Double totalAmount;
    private String shift; 
    private String effectiveFrom;
}
