package com.blacmircrosystems.Peso_granja.service;

import com.blacmircrosystems.Peso_granja.dto.response.DailyMortaityReport;
import com.blacmircrosystems.Peso_granja.dto.response.MortalityFarmReport;
import com.blacmircrosystems.Peso_granja.dto.response.MortalityHouseReport;
import com.blacmircrosystems.Peso_granja.entity.*;
import com.blacmircrosystems.Peso_granja.repository.FarmRepository;
import com.blacmircrosystems.Peso_granja.repository.FlockRepository;
import com.blacmircrosystems.Peso_granja.repository.MortalityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ReportService {
    private final MortalityRepository mortalityRepository;
    private final FlockRepository flockRepository;


    @Transactional(readOnly = true)
    public DailyMortaityReport getMortalityReportDay(
            Long flockId,
            LocalDate date
    ) {

        // 1. Buscar la parvada
        Flock flock = flockRepository.findById(flockId)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Parvada no encontrada"
                        )
                );

        Farm farm = flock.getFarm();

        // 2. Definir el rango de fechas
        LocalDateTime start = date.atStartOfDay();
        LocalDateTime end = date.plusDays(1).atStartOfDay();

        // 3. Consultar mortalidades de la parvada
        List<Mortality> mortalities =
                mortalityRepository.findByFlockAndDay(
                        flockId, start, end
                );

        // 4. Crear reporte de la granja
        MortalityFarmReport farmReport =
                new MortalityFarmReport(
                        farm.getId(),
                        farm.getName(),
                        new ArrayList<>(),
                        0
                );

        Map<Long, MortalityHouseReport> houseMap =
                new LinkedHashMap<>();

        // 5. Agrupar por caseta
        for (Mortality mortality : mortalities) {

            PoultryHouse poultryHouse =
                    mortality.getFlockHouse().getPoultryHouse();

            MortalityHouseReport houseReport =
                    houseMap.computeIfAbsent(
                            poultryHouse.getId(),
                            id -> new MortalityHouseReport(
                                    poultryHouse.getId(),
                                    poultryHouse.getNumberPoultry(),
                                    0,
                                    0,
                                    0
                            )
                    );

            houseReport.setMaleDeaths(
                    houseReport.getMaleDeaths()
                            + mortality.getMaleDeaths()
            );

            houseReport.setFemaleDeaths(
                    houseReport.getFemaleDeaths()
                            + mortality.getFemaleDeaths()
            );

            houseReport.setTotalDeaths(
                    houseReport.getMaleDeaths()
                            + houseReport.getFemaleDeaths()
            );
        }

        // 6. Agregar las casetas
        farmReport.getHouses().addAll(houseMap.values());

        // 7. Calcular total de mortalidad
        int totalDeaths = houseMap.values()
                .stream()
                .mapToInt(MortalityHouseReport::getTotalDeaths)
                .sum();

        farmReport.setTotalDeaths(totalDeaths);
        DailyMortaityReport report =
                new DailyMortaityReport(date, List.of(farmReport));

        System.out.println(report);
        return report;
    }

}
