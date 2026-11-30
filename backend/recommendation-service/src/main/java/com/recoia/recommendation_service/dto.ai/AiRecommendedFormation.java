package com.recoia.recommendation_service.dto.ai;

public record AiRecommendedFormation(
    Long formationId,
    String title,
    String category,
    String level,
    double score
) {}
