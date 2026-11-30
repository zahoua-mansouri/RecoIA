package com.recoia.interaction_service.controller;

import com.recoia.interaction_service.repository.FeedbackRepository;
import com.recoia.interaction_service.repository.InteractionRepository;

import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/statistics")
@CrossOrigin(origins = "*")
public class StatisticsController {

    private final InteractionRepository interactionRepository;
    private final FeedbackRepository feedbackRepository;

    public StatisticsController(
            InteractionRepository interactionRepository,
            FeedbackRepository feedbackRepository) {
        this.interactionRepository = interactionRepository;
        this.feedbackRepository = feedbackRepository;
    }

    @GetMapping
    public Map<String, Long> getStatistics() {

        long totalInteractions = interactionRepository.count();

        long totalViews = interactionRepository.countByType("VIEW");

        long totalFavorites = interactionRepository
                .findAll()
                .stream()
                .filter(i -> "FAVORITE".equals(i.getType()))
                .count();

        long totalRatings = interactionRepository
                .findAll()
                .stream()
                .filter(i -> "RATING".equals(i.getType()))
                .count();

        long accepted = feedbackRepository
                .findByDecision("ACCEPTED").size();

        long rejected = feedbackRepository
                .findByDecision("REJECTED").size();

        return Map.of(
                "totalInteractions", totalInteractions,
                "totalViews", totalViews,
                "totalFavorites", totalFavorites,
                "totalRatings", totalRatings,
                "acceptedRecommendations", accepted,
                "rejectedRecommendations", rejected
        );
    }
}
