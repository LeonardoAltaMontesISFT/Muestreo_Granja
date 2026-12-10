package com.blacmircrosystems.Peso_granja.controller;

import com.blacmircrosystems.Peso_granja.dto.FeedRecordRequest;
import com.blacmircrosystems.Peso_granja.dto.response.FeedRecordResponse;
import com.blacmircrosystems.Peso_granja.entity.FeedRecord;
import com.blacmircrosystems.Peso_granja.service.FeedRecordService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/api/consumo")
public class FeedRecordController {
    private final FeedRecordService service;
    @PostMapping
    public ResponseEntity<FeedRecordResponse> create(@RequestBody FeedRecordRequest request){
        FeedRecordResponse response = service.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    @GetMapping("/parvadacaseta/{idFlockHouse}")
    public ResponseEntity<List<FeedRecordResponse>> getByFlockHouse(@PathVariable Long idFlockHouse){
        return ResponseEntity.ok(service.getByFlockHouse(idFlockHouse));
    }
    @GetMapping("/suma/{idFlockHouse}")
    public  ResponseEntity<Double> sumByFlockHouse(@PathVariable Long idFlockHouse){
        return ResponseEntity.ok(service.sumByFlockHouse(idFlockHouse));
    }
    @PutMapping("/{idfeedRecord}")
    public ResponseEntity<FeedRecordResponse> update(@PathVariable Long idfeedRecord,@RequestBody FeedRecordRequest request){
        FeedRecordResponse response= service.update(idfeedRecord,request);
        return ResponseEntity.ok(response);
    }
    @DeleteMapping("/{idFeedRecord}")
    public ResponseEntity<Void> delete(@PathVariable Long idFeedRecord){
        service.delete(idFeedRecord);
        return ResponseEntity.noContent().build();
    }
}
