package com.blacmircrosystems.Peso_granja.repository;

import com.blacmircrosystems.Peso_granja.entity.FlockHouse;
import com.blacmircrosystems.Peso_granja.enums.FlockHouseStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FlockHouseRepository extends JpaRepository<FlockHouse,Long> {
boolean existsByFlockIdAndPoultryHouseId(Long flockId, Long poultryhouseId);

    List<FlockHouse> findByFlockId(Long flocId);
    Optional<FlockHouse> findByFlock_IdAndPoultryHouse_Id(
            Long flockId,
            Long poultryHouseId
    );
    List<FlockHouse> findByFlockIdAndStatus(
            Long flockId,
            FlockHouseStatus status
    );
}
