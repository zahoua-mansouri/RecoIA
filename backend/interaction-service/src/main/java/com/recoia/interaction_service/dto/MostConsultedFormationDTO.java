package com.recoia.interaction_service.dto;

public class MostConsultedFormationDTO {

    private Long formationId;
    private Long consultationCount;

    public MostConsultedFormationDTO(Long formationId, Long consultationCount) {
        this.formationId = formationId;
        this.consultationCount = consultationCount;
    }

    public Long getFormationId() {
        return formationId;
    }

    public Long getConsultationCount() {
        return consultationCount;
    }
}