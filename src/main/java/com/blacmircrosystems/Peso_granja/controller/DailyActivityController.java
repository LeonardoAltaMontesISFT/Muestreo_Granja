package com.blacmircrosystems.Peso_granja.controller;

import com.blacmircrosystems.Peso_granja.dto.request.DailyActivityRequest;
import com.blacmircrosystems.Peso_granja.dto.response.DailyActivityResponse;
import com.blacmircrosystems.Peso_granja.entity.DailyActivity;
import com.blacmircrosystems.Peso_granja.enums.DailyActivityStatus;
import com.blacmircrosystems.Peso_granja.service.DailyActivityService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/api/actividades")
public class DailyActivityController {
    private final DailyActivityService service;
    @PostMapping
    public ResponseEntity<DailyActivityResponse> create(@RequestBody DailyActivityRequest request){
        DailyActivityResponse response = service.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    @GetMapping("/encargado/{id}")
    public ResponseEntity<List<DailyActivityResponse>> getAllByFarmManager(@PathVariable Long id){
        List<DailyActivityResponse> list= service.getAllByFarmManager(id);
        return ResponseEntity.ok(list);
    }
    @GetMapping("/pendiente/encargado/{idFarmManager}")
    public ResponseEntity<List<DailyActivityResponse>> getAllByFarmManagerPending(@PathVariable Long idFarmManager){
        List<DailyActivityResponse> list = service.getAllByFarmManagerPending(idFarmManager);
        return ResponseEntity.ok(list);
    }
    @PutMapping("/{idDailyActivity}/estado/{status}")
    public ResponseEntity<DailyActivityResponse>  updateStatus(@PathVariable Long idDailyActivity,@PathVariable DailyActivityStatus status){
        DailyActivityResponse response =service.update(idDailyActivity, status);
        return ResponseEntity.ok(response);
    }
}
