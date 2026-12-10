package com.blacmircrosystems.Peso_granja.dto.response;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
public class FeedRecordResponse {
    private Long id;
    private double amount;
    private double consumpPerBird;
    private LocalDateTime recordAt;
}

