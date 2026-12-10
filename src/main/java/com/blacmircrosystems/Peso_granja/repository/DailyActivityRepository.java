package com.blacmircrosystems.Peso_granja.repository;

import com.blacmircrosystems.Peso_granja.entity.DailyActivity;
import com.blacmircrosystems.Peso_granja.enums.DailyActivityStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DailyActivityRepository extends JpaRepository<DailyActivity,Long> {
    //Craer un metdo para listar las listas pendientes por encargado
    List<DailyActivity> findByFarmManagerId(Long id);
    List<DailyActivity> findByFarmManagerIdAndStatus(Long id, DailyActivityStatus status);

}
