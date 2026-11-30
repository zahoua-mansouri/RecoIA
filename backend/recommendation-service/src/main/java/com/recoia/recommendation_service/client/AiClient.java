package com.recoia.recommendation_service.client;

import com.recoia.recommendation_service.dto.FormationDTO;
import com.recoia.recommendation_service.dto.RecommendationRequest;
import com.recoia.recommendation_service.dto.ai.AiRecommendationResponse;
import com.recoia.recommendation_service.dto.interaction.InteractionDTO;
import com.recoia.recommendation_service.dto.interaction.FeedbackDTO;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;

@Component
public class AiClient {

    private final RestClient restClient;

    public AiClient(RestClient.Builder builder) {
        this.restClient = builder
                .baseUrl("http://localhost:8000")
                .build();
    }

    public AiRecommendationResponse getRecommendations(
            RecommendationRequest request,
            List<FormationDTO> formations,
            List<InteractionDTO> interactions,
            List<FeedbackDTO> feedbacks) {

        AiRequest aiRequest = new AiRequest(
                request.getStudentId(),
                request.getAcademicLevel(),
                request.getInterests(),
                request.getPreferredFormat(),
                formations,
                interactions,
                feedbacks
        );

        return restClient.post()
                .uri("/recommend")
                .body(aiRequest)
                .retrieve()
                .body(AiRecommendationResponse.class);
    }

    public record AiRequest(
            Long studentId,
            String academicLevel,
            List<String> interests,
            String preferredFormat,
            List<FormationDTO> formations,
            List<InteractionDTO> interactions,
            List<FeedbackDTO> feedbacks
    ) {}
}
