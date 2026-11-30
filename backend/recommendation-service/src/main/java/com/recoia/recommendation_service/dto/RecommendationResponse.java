package com.recoia.recommendation_service.dto;

import java.time.LocalDateTime;
import java.util.List;

public class RecommendationResponse {

    private Long studentId;
    private LocalDateTime generatedAt;
    private List<RecommendedFormation> recommendations;

    public RecommendationResponse() {
    }

    public RecommendationResponse(Long studentId,
            List<RecommendedFormation> recommendations) {
        this.studentId = studentId;
        this.generatedAt = LocalDateTime.now();
        this.recommendations = recommendations;
    }

    public Long getStudentId() { return studentId; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }

    public LocalDateTime getGeneratedAt() { return generatedAt; }
    public void setGeneratedAt(LocalDateTime generatedAt) {
        this.generatedAt = generatedAt;
    }

    public List<RecommendedFormation> getRecommendations() {
        return recommendations;
    }

    public void setRecommendations(List<RecommendedFormation> recommendations) {
        this.recommendations = recommendations;
    }
}
