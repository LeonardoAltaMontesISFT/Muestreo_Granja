package com.blacmircrosystems.Peso_granja.repository;

import com.blacmircrosystems.Peso_granja.entity.FarmManager;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FarmManagerRepository extends JpaRepository<FarmManager,Long> {
    FarmManager findByUserAccountUsername(String name);
    List<FarmManager> findByVeterinarianId(Long id);
}
