package com.recoia.catalog_service.repository;

import com.recoia.catalog_service.entity.Formation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FormationRepository extends JpaRepository<Formation, Long> {

    List<Formation> findByCategoryIgnoreCase(String category);

    List<Formation> findByLevelIgnoreCase(String level);

    List<Formation> findByFormatIgnoreCase(String format);

    List<Formation> findByTitleContainingIgnoreCase(String title);
}
