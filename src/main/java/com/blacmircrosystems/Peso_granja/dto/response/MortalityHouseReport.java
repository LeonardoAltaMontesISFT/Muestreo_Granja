package com.blacmircrosystems.Peso_granja.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Data
public class MortalityHouseReport {
    private Long poultryHouseId;
    private String houseNumber;
    private int maleDeaths;
    private int femaleDeaths;
    private int totalDeaths;
}
