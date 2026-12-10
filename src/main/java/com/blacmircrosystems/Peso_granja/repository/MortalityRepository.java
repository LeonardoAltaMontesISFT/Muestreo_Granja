package com.blacmircrosystems.Peso_granja.repository;

import com.blacmircrosystems.Peso_granja.entity.Mortality;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface MortalityRepository  extends JpaRepository<Mortality,Long> {
    @Query("""
        SELECT
            COALESCE(SUM(m.maleDeaths), 0) AS maleDeaths,
            COALESCE(SUM(m.femaleDeaths), 0) AS femaleDeaths
        FROM Mortality m
        WHERE m.flockHouse.id = :flockHouseId
    """)
    MortalityTotal getTotalsByFlockHouseId(
            @Param("flockHouseId") Long flockHouseId
    );
    List<Mortality> findByFlockHouseId(Long id);
    @Query("""
    SELECT COALESCE(
        SUM(m.maleDeaths + m.femaleDeaths),
        0
    )
    FROM Mortality m
    WHERE m.flockHouse.flock.id = :flockId
""")
    Long sumTotalDeathsByFlockId(
            @Param("flockId") Long flockId
    );
    List<Mortality> findByFlockHouse_Flock_Id(Long flockId);
    @Query("""
    SELECT m
    FROM Mortality m
    WHERE m.flockHouse.flock.id = :flockId
    AND m.recordAt >= :start
    AND m.recordAt < :end
    ORDER BY m.flockHouse.id, m.recordAt
""")
    List<Mortality> findByFlockAndDay(
            @Param("flockId") Long flockId,
            @Param("start") LocalDateTime start,
            @Param("end") LocalDateTime end
    );

    //Metodo que me ayudar agenerar reporte
    @Query("""
    SELECT m
    FROM Mortality m
    WHERE m.recordAt >= :start
    AND m.recordAt < :end
""")
    List<Mortality> findByDay(
            @Param("start") LocalDateTime start,
            @Param("end") LocalDateTime end
    );
    boolean existsByFlockHouseIdAndRecordAtGreaterThanEqualAndRecordAtLessThan(
            Long flockHouseId,
            LocalDateTime start,
            LocalDateTime end
    );


    @Query("""
    SELECT DISTINCT m.flockHouse.id
    FROM Mortality m
    WHERE m.flockHouse.id IN :ids
    AND m.recordAt >= :start
    AND m.recordAt < :end
""")
    List<Long> findRegisteredFlockHouseIds(
            @Param("ids") List<Long> ids,
            @Param("start") LocalDateTime start,
            @Param("end") LocalDateTime end
    );


}
