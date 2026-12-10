package com.blacmircrosystems.Peso_granja.dto.response;

import lombok.*;

import java.util.List;

@Getter@Setter
@NoArgsConstructor
@AllArgsConstructor
@Data

public class MortalityFarmReport {
    private Long idFarm;
    private String farmName;
    private List<MortalityHouseReport> houses;
    private long totalDeaths;
}
