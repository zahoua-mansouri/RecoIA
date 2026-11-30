package com.recoia.recommendation_service.dto;

public class FormationDTO {

    private Long id;
    private String title;
    private String description;
    private String category;
    private String level;
    private String skills;
    private String format;

    public FormationDTO() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) {
        this.description = description;
    }

    public String getCategory() { return category; }
    public void setCategory(String category) {
        this.category = category;
    }

    public String getLevel() { return level; }
    public void setLevel(String level) { this.level = level; }

    public String getSkills() { return skills; }
    public void setSkills(String skills) { this.skills = skills; }

    public String getFormat() { return format; }
    public void setFormat(String format) { this.format = format; }
}
