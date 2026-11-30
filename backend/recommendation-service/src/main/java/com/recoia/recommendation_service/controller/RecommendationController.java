package com.recoia.recommendation_service.controller;

import com.recoia.recommendation_service.dto.RecommendationRequest;
import com.recoia.recommendation_service.dto.RecommendationResponse;
import com.recoia.recommendation_service.service.RecommendationService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/recommendations")
@CrossOrigin("*")
public class RecommendationController {

    private final RecommendationService recommendationService;

    public RecommendationController(
            RecommendationService recommendationService) {
        this.recommendationService = recommendationService;
    }

    @GetMapping("/test")
    public String test() {
        return "RecoIA Recommendation Service is working!";
    }

    @PostMapping("/{studentId}")
    public RecommendationResponse getRecommendations(
            @PathVariable Long studentId,
            @RequestBody RecommendationRequest request) {

        request.setStudentId(studentId);

        return recommendationService.generateRecommendations(request);
    }
}
