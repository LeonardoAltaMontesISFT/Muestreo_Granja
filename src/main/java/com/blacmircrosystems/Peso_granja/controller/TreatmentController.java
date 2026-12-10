package com.blacmircrosystems.Peso_granja.controller;

import com.blacmircrosystems.Peso_granja.dto.request.TreatmentRequest;
import com.blacmircrosystems.Peso_granja.dto.response.TreatmentResponse;
import com.blacmircrosystems.Peso_granja.enums.TreatmenStatus;
import com.blacmircrosystems.Peso_granja.service.TreatmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/api/tratamientos")
public class TreatmentController {
    private final TreatmentService service;

    @PostMapping
    public ResponseEntity<TreatmentResponse> create(
            @RequestBody TreatmentRequest request
    ) {
        TreatmentResponse response = service.create(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping("/parvada/{idFlock}")
    public ResponseEntity<List<TreatmentResponse>> getByFlock(
            @PathVariable Long idFlock
    ) {
        return ResponseEntity.ok(
                service.getByFlock(idFlock)
        );
    }

    @GetMapping("/parvada/{idFlock}/pendientes")
    public ResponseEntity<List<TreatmentResponse>> getPendingByFlock(
            @PathVariable Long idFlock
    ) {
        return ResponseEntity.ok(
                service.getByFlockAndStatusPending(idFlock)
        );
    }

    @PutMapping("/{idTreatment}/estado/{status}")
    public ResponseEntity<TreatmentResponse> updateStatus(
            @PathVariable Long idTreatment,
            @PathVariable TreatmenStatus status
    ) {
        return ResponseEntity.ok(
                service.update(idTreatment, status)
        );
    }
}
