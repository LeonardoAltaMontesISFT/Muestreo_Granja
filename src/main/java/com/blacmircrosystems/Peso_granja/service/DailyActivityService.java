package com.blacmircrosystems.Peso_granja.service;

import com.blacmircrosystems.Peso_granja.dto.request.DailyActivityRequest;
import com.blacmircrosystems.Peso_granja.dto.response.DailyActivityResponse;
import com.blacmircrosystems.Peso_granja.entity.DailyActivity;
import com.blacmircrosystems.Peso_granja.entity.FarmManager;
import com.blacmircrosystems.Peso_granja.entity.Veterinarian;
import com.blacmircrosystems.Peso_granja.enums.DailyActivityStatus;
import com.blacmircrosystems.Peso_granja.mapper.DailyActivityMapper;
import com.blacmircrosystems.Peso_granja.repository.DailyActivityRepository;
import com.blacmircrosystems.Peso_granja.repository.FarmManagerRepository;
import com.blacmircrosystems.Peso_granja.repository.VeterinarianRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DailyActivityService {
    private final DailyActivityRepository repository;
    private final FarmManagerRepository managerRepository;
    private final VeterinarianRepository veterinarianRepository;
    private final DailyActivityMapper mapper;
    @Transactional
    public DailyActivityResponse create(DailyActivityRequest request){
        FarmManager farmManager = managerRepository.findById(request.getIdfarmManager()).orElseThrow(()-> new RuntimeException("Encargado no encontrado"));
        Veterinarian veterinarian = veterinarianRepository.findById(request.getIdVeterinarian()).orElseThrow(()-> new RuntimeException("Veterinario no encontrado"));
        DailyActivity dailyActivity = mapper.toEntity(request);
        dailyActivity.setFarmManager(farmManager);
        dailyActivity.setVeterinarian(veterinarian);
        dailyActivity.setCompleteAt(null);
        DailyActivity save = repository.save(dailyActivity);
        return  mapper.toResponse(save);
    }

    public List<DailyActivityResponse> getAllByFarmManager(Long idFarmManager){
        FarmManager farmManager = managerRepository.findById(idFarmManager).orElseThrow(()-> new RuntimeException("Encargado no encontrado"));
        List<DailyActivity> list = repository.findByFarmManagerId(farmManager.getId());
        return list.stream().map(mapper::toResponse).toList();
    }
    public List<DailyActivityResponse> getAllByFarmManagerPending(Long idFarmManager){
        FarmManager farmManager = managerRepository.findById(idFarmManager).orElseThrow(()-> new RuntimeException("Encargado no encontrado"));
        List<DailyActivity>list = repository.findByFarmManagerIdAndStatus(farmManager.getId(), DailyActivityStatus.PENDING);
        return list.stream().map(mapper::toResponse).toList();
    }
    @Transactional
    public DailyActivityResponse update(Long idDailyActivity,DailyActivityStatus status){
        DailyActivity dailyActivity = repository.findById(idDailyActivity).orElseThrow(()-> new RuntimeException("Actividad no encontrada"));
        if(status== DailyActivityStatus.COMPLETED){
            dailyActivity.setStatus(status);
            LocalDate date = LocalDate.now();
            dailyActivity.setCompleteAt(date);
        }else {
            dailyActivity.setStatus(status);
        }
        DailyActivity save = repository.save(dailyActivity);
        return mapper.toResponse(save);
    }

}
