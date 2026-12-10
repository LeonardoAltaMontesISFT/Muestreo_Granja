package com.blacmircrosystems.Peso_granja.controller;

import com.blacmircrosystems.Peso_granja.dto.response.DailyMortaityReport;
import com.blacmircrosystems.Peso_granja.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.LocalDate;

@Controller
@RequiredArgsConstructor
@RequestMapping("/api/reporte")
public class ReportController {
    private final ReportService reportService;
    @GetMapping("/mortalidad/{flockId}/{date}")
    public ResponseEntity<DailyMortaityReport> getReportMortality(@PathVariable       Long flockId,
                                                                @PathVariable  LocalDate date){
        DailyMortaityReport reponse= reportService.getMortalityReportDay(flockId, date);
        return ResponseEntity.ok(reponse);
    }
}
