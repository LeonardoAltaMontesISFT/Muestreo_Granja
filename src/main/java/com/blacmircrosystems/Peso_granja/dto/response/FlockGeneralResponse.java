package com.blacmircrosystems.Peso_granja.dto.response;

import com.blacmircrosystems.Peso_granja.enums.FlockStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class FlockGeneralResponse {
    private Long id;
    private String code;
    private FlockStatus status;
    private String nameFarm;
    private LocalDate startTime;
    private LocalDate closed;
    private Integer totalDeaths;
    private Integer ageProm;
    private Integer totalBirdInitial;
    private Integer maleBirds;
    private Integer femaleBirds;
}
