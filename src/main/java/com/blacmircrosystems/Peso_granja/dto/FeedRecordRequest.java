package com.blacmircrosystems.Peso_granja.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class FeedRecordRequest {
    private double amount;
    private Long idFlockHouse;
}
