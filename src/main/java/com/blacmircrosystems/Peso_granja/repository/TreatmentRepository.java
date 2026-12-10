package com.blacmircrosystems.Peso_granja.repository;

import com.blacmircrosystems.Peso_granja.entity.Treatment;
import com.blacmircrosystems.Peso_granja.enums.TreatmenStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TreatmentRepository extends JpaRepository<Treatment,Long> {
    List<Treatment> findByFlockId(Long id);
    List<Treatment> findByFlockIdAndStatus(Long id, TreatmenStatus status);
}
