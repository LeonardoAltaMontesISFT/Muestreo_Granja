package com.blacmircrosystems.Peso_granja.repository;

import com.blacmircrosystems.Peso_granja.entity.FeedRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FeedRecordRepository extends JpaRepository<FeedRecord,Long> {
    @Query("""
    SELECT COALESCE(SUM(m.amount), 0)
    FROM FeedRecord m
    WHERE m.flockHouse.id = :flockHouseId
""")
    Double sumFeedRecordByFlockHouseId(
            @Param("flockHouseId") Long flockHouseId
    );
    List<FeedRecord> findByFlockHouseId(Long id);
}
