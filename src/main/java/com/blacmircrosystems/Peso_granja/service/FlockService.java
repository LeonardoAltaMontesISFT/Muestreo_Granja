package com.blacmircrosystems.Peso_granja.service;

import com.blacmircrosystems.Peso_granja.dto.request.FlockRequest;
import com.blacmircrosystems.Peso_granja.dto.response.FlockGeneralResponse;
import com.blacmircrosystems.Peso_granja.dto.response.FlockResponse;
import com.blacmircrosystems.Peso_granja.dto.response.FlockStatusResponse;
import com.blacmircrosystems.Peso_granja.entity.*;
import com.blacmircrosystems.Peso_granja.enums.FlockStatus;
import com.blacmircrosystems.Peso_granja.mapper.FlockMapper;
import com.blacmircrosystems.Peso_granja.repository.*;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class FlockService {
    private final FlockRepository flockRepository;
    private final FlockMapper flockMapper;
    private final FarmRepository farmRepository;
    private final PoultryHouseRepository poultryHouseRepository;
    private final FlockHouseRepository flockHouseRepository;
    private final MortalityRepository mortalityRepository;

    public FlockResponse create(FlockRequest request){
        if (flockRepository.existsByFarmIdAndStatus(request.getFarmId(), FlockStatus.OPEN)){
            throw new IllegalArgumentException("Ya existe una parvada activa en esta granja");
        }
        Farm farm = farmById(request.getFarmId());
        Flock flock= flockMapper.toEntity(request);
        flock.setFarm(farm);
        Flock saved= flockRepository.save(flock);
        return flockMapper.toResponse(saved);
    }
    @Transactional
    public List<FlockResponse> getAll(){
            return flockRepository.findAllByOrderByCreatedDateDesc().stream().map(flockMapper::toResponse).toList();
    }
    public FlockResponse getById(Long id){
         Flock flock = flockRepository.findById(id).orElseThrow(()-> new RuntimeException("Parvada no encontrada"));
         return flockMapper.toResponse(flock);
        }
//Creacion de metodo para listar parvadas por granjas pendiente

    private Farm farmById(Long id){
        return farmRepository.findById(id).orElseThrow(()-> new RuntimeException("Granja no encontrada"));
    }
    public FlockResponse update(FlockRequest request, Long id){
            Flock existing = flockRepository.findById(id).orElseThrow(()-> new RuntimeException("Parvada no encontrada "));
            existing.setCode(request.getCode());
            Flock saves = flockRepository.save(existing);
            return flockMapper.toResponse(saves);
    }
    public void delete  (Long id){
        Flock flock = flockRepository.findById(id).orElseThrow(()-> new RuntimeException("Parvada no encontrada"));
        flockRepository.delete(flock);
    }
    public FlockStatusResponse getStatusUltiate(Long idFarm){
        Flock flock = flockRepository.findFirstByFarm_IdOrderByStartTimeDesc(idFarm).orElse(null);
        if(flock==null){
            return  null;
        }
        FlockStatusResponse response = new FlockStatusResponse();
        response.setFlockStatus(flock.getStatus());
        response.setIdFlock(flock.getId());
        return response;
    }
    public FlockGeneralResponse getInformationUltimateByFlock(Long idFarm) {

        Flock flock = flockRepository
                .findFirstByFarm_IdOrderByStartTimeDesc(idFarm)
                .orElse(null);
        if (flock == null) {
            return null;
        }

        Long totalDeaths =
                mortalityRepository.sumTotalDeathsByFlockId(
                        flock.getId()
                );
        List< FlockHouse> list = flockHouseRepository.findByFlockId(flock.getId());
        Integer initialfemaleflock= list.stream().mapToInt(FlockHouse::getInitialFemaleBirdCount).sum();
        Integer initialMaleFlock = list.stream().mapToInt(FlockHouse::getInitialMaleBirdCount).sum();
        long age = ChronoUnit.DAYS.between(
                flock.getStartTime(),
                LocalDate.now()
        );

        FlockGeneralResponse response = new FlockGeneralResponse();

        response.setId(flock.getId());
        response.setCode(flock.getCode());
        response.setStatus(flock.getStatus());
        response.setNameFarm(flock.getFarm().getName());
        response.setStartTime(flock.getStartTime());
        response.setClosed(flock.getCloseTime());
        response.setTotalDeaths(totalDeaths.intValue());
        response.setAgeProm((int) age);
        response.setTotalBirdInitial(initialMaleFlock+initialfemaleflock);
        response.setMaleBirds(initialMaleFlock);
        response.setFemaleBirds(initialfemaleflock);
        ;
        return response;
    }
}
