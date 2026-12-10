package com.blacmircrosystems.Peso_granja.dto.request;

import com.blacmircrosystems.Peso_granja.enums.DoseUnit;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TreatmentRequest {
    private LocalDate dateAplication;
    private Integer applicationDays;
    private String medicationName;
    private Double doseAmount;
    private DoseUnit doseUnit;
    private String instruction;
    private Long idFlock;
}
