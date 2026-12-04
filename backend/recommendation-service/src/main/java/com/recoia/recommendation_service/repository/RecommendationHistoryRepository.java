package com.recoia.recommendation_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.recoia.recommendation_service.entity.RecommendationHistory;

import java.util.List;

public interface RecommendationHistoryRepository
        extends JpaRepository<RecommendationHistory, Long> {

    @Query("""
        SELECT h.formationId, h.formationTitle, COUNT(h.id)
        FROM RecommendationHistory h
        GROUP BY h.formationId, h.formationTitle
        ORDER BY COUNT(h.id) DESC
    """)
    List<Object[]> findMostRecommended();
}