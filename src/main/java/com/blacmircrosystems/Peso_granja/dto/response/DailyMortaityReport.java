package com.blacmircrosystems.Peso_granja.dto.response;

import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Data
public class DailyMortaityReport {
    private LocalDate date;
    private List<MortalityFarmReport> farmReports;
}
