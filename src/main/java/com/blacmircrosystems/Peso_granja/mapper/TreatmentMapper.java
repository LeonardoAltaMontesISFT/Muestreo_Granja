package com.blacmircrosystems.Peso_granja.mapper;

import com.blacmircrosystems.Peso_granja.dto.request.TreatmentRequest;
import com.blacmircrosystems.Peso_granja.dto.response.TreatmentResponse;
import com.blacmircrosystems.Peso_granja.entity.Treatment;
import com.blacmircrosystems.Peso_granja.enums.TreatmenStatus;
import org.springframework.stereotype.Component;

@Component
public class TreatmentMapper {
    public Treatment toEntity(TreatmentRequest request){
        Treatment treatment = new Treatment();
        treatment.setApplicationDays(request.getApplicationDays());
        treatment.setDateApplication(request.getDateAplication());
        treatment.setDoseAmount(request.getDoseAmount());
        treatment.setDoseUnit(request.getDoseUnit());
        treatment.setInstructions(request.getInstruction());
        treatment.setMedicationName(request.getMedicationName());
        treatment.setStatus(TreatmenStatus.PENDING);
        return treatment;
    }
    public  TreatmentResponse toResponse(Treatment treatment){
        TreatmentResponse response = new TreatmentResponse();
        response.setId(treatment.getId());
        response.setApplicationDays(treatment.getApplicationDays());
        response.setDateApplication(treatment.getDateApplication());
        response.setDoseAmount(treatment.getDoseAmount());
        response.setDoseUnit(treatment.getDoseUnit());
        response.setFlockId(treatment.getFlock().getId());
        response.setInstructions(treatment.getInstructions());
        response.setMedicationName(treatment.getMedicationName());
        response.setRecordAt(treatment.getRecordAt());
        response.setStatus(treatment.getStatus());
        return response;
    }
}
