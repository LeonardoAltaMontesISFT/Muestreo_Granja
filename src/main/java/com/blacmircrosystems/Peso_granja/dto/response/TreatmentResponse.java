package com.blacmircrosystems.Peso_granja.dto.response;

import com.blacmircrosystems.Peso_granja.enums.DoseUnit;
import com.blacmircrosystems.Peso_granja.enums.TreatmenStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter@AllArgsConstructor
@NoArgsConstructor
public class TreatmentResponse {
    private Long id;

    private LocalDate dateApplication;

    private Integer applicationDays;

    private String medicationName;

    private Double doseAmount;

    private DoseUnit doseUnit;

    private String instructions;

    private LocalDateTime recordAt;

    private Long flockId;
    private TreatmenStatus status;
    }
