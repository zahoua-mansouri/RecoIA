package com.recoia.recommendation_service.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.recoia.recommendation_service.dto.RecommendationRequest;
import com.recoia.recommendation_service.dto.RecommendationResponse;
import com.recoia.recommendation_service.service.RecommendationHistoryRepository;

@RestController
@RequestMapping("/api/recommendations")
public class RecommendationController {

    private final RecommendationHistoryRepository recommendationService;

    public RecommendationController(
            RecommendationHistoryRepository recommendationService) {
        this.recommendationService = recommendationService;
    }

    @GetMapping("/test")
    public String test() {
        return "RecoIA Recommendation Service is working!";
    }

    @PostMapping("/{studentId}")
    public RecommendationResponse getRecommendations(
            @PathVariable Long studentId,
            @RequestBody RecommendationRequest request,
            @RequestHeader("Authorization") String authorization) {

        request.setStudentId(studentId);

        return recommendationService.generateRecommendations(
                request,
                authorization
        );
    }
}
