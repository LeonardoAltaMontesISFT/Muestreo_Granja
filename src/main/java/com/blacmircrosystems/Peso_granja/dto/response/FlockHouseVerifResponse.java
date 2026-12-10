package com.blacmircrosystems.Peso_granja.dto.response;

import com.blacmircrosystems.Peso_granja.enums.FlockHouseStatus;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
public class FlockHouseVerifResponse {
    private Long id;
    private FlockHouseStatus status;
    private Long  idFlock;
    private Long  idPoultryHouse;
    private String codeFlock;
    private String numberPoultryHose;
}
