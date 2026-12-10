package com.blacmircrosystems.Peso_granja.service;

import com.blacmircrosystems.Peso_granja.dto.FeedRecordRequest;
import com.blacmircrosystems.Peso_granja.dto.response.FeedRecordResponse;
import com.blacmircrosystems.Peso_granja.entity.FeedRecord;
import com.blacmircrosystems.Peso_granja.entity.FlockHouse;
import com.blacmircrosystems.Peso_granja.mapper.FeedRecordMapper;
import com.blacmircrosystems.Peso_granja.repository.FeedRecordRepository;
import com.blacmircrosystems.Peso_granja.repository.FlockHouseRepository;
import com.blacmircrosystems.Peso_granja.repository.MortalityRepository;
import com.blacmircrosystems.Peso_granja.repository.MortalityTotal;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FeedRecordService {
    private final FeedRecordRepository repository;
    private  final FeedRecordMapper mapper;
    private final FlockHouseRepository flockHouseRepository;
    private final MortalityRepository mortalityRepository;
    public FeedRecordResponse create(FeedRecordRequest request){
        FlockHouse flockHouse = flockHouseRepository.findById(request.getIdFlockHouse()).orElseThrow(()-> new RuntimeException("Parvada en caseta no encontrada"));
        MortalityTotal mortalityTotal = mortalityRepository.getTotalsByFlockHouseId(flockHouse.getId());
        long totalMotalidad = mortalityTotal.getFemaleDeaths() + mortalityTotal.getMaleDeaths();
        long initialBirds = flockHouse.getInitialFemaleBirdCount()+flockHouse.getInitialMaleBirdCount();
        long restant= initialBirds-totalMotalidad;
        double comsuptionPerBird= request.getAmount()/(double) restant;
        FeedRecord feedRecord= mapper.toEntity(request);
        feedRecord.setFlockHouse(flockHouse);
        feedRecord.setConsumpPerBird(comsuptionPerBird);
        FeedRecord save= repository.save(feedRecord);
        return mapper.toResponse(save);
    }
    public List<FeedRecordResponse> getByFlockHouse(Long id){
        return repository.findByFlockHouseId(id).stream().map(mapper::toResponse).toList();
    }
    public double sumByFlockHouse(Long id){
        return repository.sumFeedRecordByFlockHouseId(id);
    }
    public FeedRecordResponse update(Long idFeedRecord,FeedRecordRequest request){
        FlockHouse flockHouse = flockHouseRepository.findById(request.getIdFlockHouse()).orElseThrow(()-> new RuntimeException("Parvada en caseta no encontrada"));
        FeedRecord feedRecord = repository.findById(idFeedRecord).orElseThrow(()-> new RuntimeException("Registro de consumo no encontrado"));
        feedRecord.setAmount(request.getAmount());
        FeedRecord update = repository.save(feedRecord);
        return mapper.toResponse(update);
    }
    public void delete(Long idFeedRecord){
        FeedRecord feedRecord = repository.findById(idFeedRecord).orElseThrow(()-> new RuntimeException("Registro de consumo no encontrado"));
        repository.delete(feedRecord);
    }


}
