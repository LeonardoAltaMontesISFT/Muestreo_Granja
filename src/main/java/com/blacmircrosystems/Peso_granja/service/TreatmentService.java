package com.blacmircrosystems.Peso_granja.service;

import com.blacmircrosystems.Peso_granja.dto.request.TreatmentRequest;
import com.blacmircrosystems.Peso_granja.dto.response.TreatmentResponse;
import com.blacmircrosystems.Peso_granja.entity.Flock;
import com.blacmircrosystems.Peso_granja.entity.Treatment;
import com.blacmircrosystems.Peso_granja.enums.TreatmenStatus;
import com.blacmircrosystems.Peso_granja.mapper.TreatmentMapper;
import com.blacmircrosystems.Peso_granja.repository.FlockRepository;
import com.blacmircrosystems.Peso_granja.repository.TreatmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TreatmentService {
    private final TreatmentRepository repository;
    private final TreatmentMapper mapper;
    private final FlockRepository flockRepository;
    public TreatmentResponse create(TreatmentRequest request){
        Flock flock = flockRepository.findById(request.getIdFlock()).orElseThrow(()-> new RuntimeException("Parvada no encontrada"));
        Treatment treatment = mapper.toEntity(request);
        treatment.setFlock(flock);
        Treatment save = repository.save(treatment);
        return  mapper.toResponse(save);
    }

    public List<TreatmentResponse> getByFlock(Long idFlock){
        Flock flock = flockRepository.findById(idFlock).orElseThrow(()-> new RuntimeException("Parvada no encontrada"));
        List<Treatment> list= repository.findByFlockId(flock.getId());
        return list.stream().map(mapper::toResponse).toList();
    }
    public  List<TreatmentResponse> getByFlockAndStatusPending(Long idFlock){
        Flock flock = flockRepository.findById(idFlock).orElseThrow(()-> new RuntimeException("Parvada no encontrada"));
        List<Treatment> list = repository.findByFlockIdAndStatus(flock.getId(), TreatmenStatus.PENDING);
        return list.stream().map(mapper::toResponse).toList();
    }

    public TreatmentResponse update(Long idTreatment,TreatmenStatus status){
        Treatment treatment= repository.findById(idTreatment).orElseThrow(()-> new RuntimeException("Tratamiento no encontrado"));
        treatment.setStatus(status);
        Treatment treatment1 = repository.save(treatment);
        return mapper.toResponse(treatment1);
    }

}
