package com.recoia.recommendation_service.dto;

public class RecommendedFormation {

    private Long formationId;
    private String title;
    private String category;
    private String level;
    private double score;
    private String reason;

    public RecommendedFormation() {
    }

    public RecommendedFormation(Long formationId, String title,
            String category, String level, double score, String reason) {
        this.formationId = formationId;
        this.title = title;
        this.category = category;
        this.level = level;
        this.score = score;
        this.reason = reason;
    }

    public Long getFormationId() { return formationId; }
    public void setFormationId(Long formationId) { this.formationId = formationId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getLevel() { return level; }
    public void setLevel(String level) { this.level = level; }

    public double getScore() { return score; }
    public void setScore(double score) { this.score = score; }

    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
}
