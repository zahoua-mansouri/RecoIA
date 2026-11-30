package com.recoia.recommendation_service.dto.ai;

import java.util.List;

public record AiRecommendationResponse(
    Long studentId,
    String algorithm,
    List<AiRecommendedFormation> recommendations
) {}
