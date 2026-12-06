package com.recoia.recommendation_service.service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.recoia.recommendation_service.client.AiClient;
import com.recoia.recommendation_service.client.CatalogClient;
import com.recoia.recommendation_service.client.InteractionClient;
import com.recoia.recommendation_service.dto.FormationDTO;
import com.recoia.recommendation_service.dto.RecommendationRequest;
import com.recoia.recommendation_service.dto.RecommendationResponse;
import com.recoia.recommendation_service.dto.RecommendedFormation;
import com.recoia.recommendation_service.dto.interaction.FeedbackDTO;
import com.recoia.recommendation_service.dto.interaction.InteractionDTO;
import com.recoia.recommendation_service.repository.RecommendationHistoryRepository;
import com.recoia.recommendation_service.service.RecommendationService;
import com.recoia.recommendation_service.dto.ai.AiRecommendationResponse;
import com.recoia.recommendation_service.dto.ai.AiRecommendedFormation;

@Service
public class RecommendationService {

    private final AiClient aiClient;
    private final CatalogClient catalogClient;
    private final InteractionClient interactionClient;
    private final RecommendationHistoryRepository recommendationHistoryRepository;

    public RecommendationService(
        AiClient aiClient,
        CatalogClient catalogClient,
        InteractionClient interactionClient,
        RecommendationHistoryRepository recommendationHistoryRepository) {

        this.aiClient = aiClient;
        this.catalogClient = catalogClient;
        this.interactionClient = interactionClient;
        this.recommendationHistoryRepository = recommendationHistoryRepository;
    }

    public RecommendationResponse generateRecommendations(
            RecommendationRequest request,
                String authorization) {

        Long studentId = request.getStudentId();

        List<FormationDTO> formations =
                catalogClient.getAllFormations(authorization);

        List<InteractionDTO> interactions =
                interactionClient.getStudentInteractions(studentId);

        List<FeedbackDTO> feedbacks =
                interactionClient.getStudentFeedbacks(studentId);

        AiRecommendationResponse aiResponse =
                aiClient.getRecommendations(
                        request,
                        formations,
                        interactions,
                        feedbacks
                );

        Set<String> seenFormations = new HashSet<>();

        List<RecommendedFormation> recommendations =
                aiResponse.recommendations().stream()
                        // 1. Éliminer les formations déjà acceptées ou rejetées
                        .filter(formation -> feedbacks.stream()
                        .noneMatch(feedback ->
                                feedback.getFormationId().equals(formation.formationId())
                                && ("ACCEPTED".equalsIgnoreCase(feedback.getDecision())
                                || "REJECTED".equalsIgnoreCase(feedback.getDecision()))
                        ))

                        // 2. Éliminer les doublons
                        .filter(formation -> {
                        FormationDTO catalogFormation = formations.stream()
                                .filter(f -> f.getId().equals(formation.formationId()))
                                .findFirst()
                                .orElse(null);

                        if (catalogFormation == null) {
                                return true;
                        }

                        String key = buildDuplicateKey(catalogFormation);

                        return seenFormations.add(key);
                        })

                        // 3. Convertir les résultats
                        .map(formation -> convertToRecommendedFormation(
                                formation, request, interactions, feedbacks))
                        .toList();

        List<RecommendedFormation> diversifiedRecommendations =
                diversifyRecommendations(recommendations);

        return new RecommendationResponse(
                studentId,
                diversifiedRecommendations
        );
    }

    private RecommendedFormation convertToRecommendedFormation(
            AiRecommendedFormation formation,
            RecommendationRequest request,
            List<InteractionDTO> interactions,
            List<FeedbackDTO> feedbacks) {

        String reason = generateReason(
                formation, request, interactions, feedbacks
        );

        return new RecommendedFormation(
                formation.formationId(),
                formation.title(),
                formation.category(),
                formation.level(),
                Math.round(formation.score() * 100.0) / 100.0,
                reason
        );
    }

    
        private String generateReason(
                AiRecommendedFormation formation,
                RecommendationRequest request,
                List<InteractionDTO> interactions,
                List<FeedbackDTO> feedbacks) {

        Long formationId = formation.formationId();

        boolean viewed = false;
        boolean favorited = false;
        Integer rating = null;

        for (InteractionDTO interaction : interactions) {

                if (!formationId.equals(interaction.getFormationId())) {
                continue;
                }

                String type = interaction.getType();

                if ("VIEW".equalsIgnoreCase(type)) {
                viewed = true;
                }

                if ("FAVORITE".equalsIgnoreCase(type)) {
                favorited = true;
                }

                if ("RATING".equalsIgnoreCase(type)
                        && interaction.getRating() != null) {

                rating = interaction.getRating();
                }
        }

        boolean accepted = false;
        boolean rejected = false;

        for (FeedbackDTO feedback : feedbacks) {

                if (!formationId.equals(feedback.getFormationId())) {
                continue;
                }

                if ("ACCEPTED".equalsIgnoreCase(feedback.getDecision())) {
                accepted = true;
                }

                if ("REJECTED".equalsIgnoreCase(feedback.getDecision())) {
                rejected = true;
                }
        }

        // Construire une justification détaillée
        List<String> actions = new java.util.ArrayList<>();

        if (viewed) {
                actions.add("consultée");
        }

        if (favorited) {
                actions.add("ajoutée aux favoris");
        }

        if (rating != null) {
                actions.add("notée " + rating + "/5");
        }

        if (accepted) {
                actions.add("acceptée");
        }

        if (rejected) {
                actions.add("rejetée");
        }

        if (!actions.isEmpty()) {

                String actionDescription = String.join(", ", actions);

                return "Cette formation a été " + actionDescription
                        + " par l'étudiant. Ces actions sont prises en compte "
                        + "dans le calcul de sa recommandation.";
        }

        // Vérifier la correspondance avec les centres d'intérêt
        if (request.getInterests() != null) {

                String formationText = (
                        formation.title() + " " + formation.category()
                ).toLowerCase(java.util.Locale.ROOT);

                List<String> matchingInterests = request.getInterests()
                        .stream()
                        .filter(interest -> interest != null && !interest.isBlank())
                        .filter(interest -> formationText.contains(
                                interest.toLowerCase(java.util.Locale.ROOT)))
                        .toList();

                if (!matchingInterests.isEmpty()) {

                return "Cette formation correspond aux centres d'intérêt "
                        + "déclarés par l'étudiant : "
                        + String.join(", ", matchingInterests) + ".";
                }
        }

        return "Cette formation est recommandée grâce à la similarité "
                + "entre le profil académique de l'étudiant et le contenu "
                + "de la formation.";
        }

        private String buildDuplicateKey(FormationDTO formation) {

                return String.join("|",
                        normalize(formation.getTitle()),
                        normalize(formation.getDescription()),
                        normalize(formation.getCategory()),
                        normalize(formation.getLevel()),
                        normalize(formation.getSkills()),
                        normalize(formation.getFormat())
                );
        }

        private String normalize(String value) {

                if (value == null) {
                        return "";
                }

        return value.trim()
                .toLowerCase(Locale.ROOT)
                .replaceAll("\\s+", " ");
        }
        private List<RecommendedFormation> diversifyRecommendations(
        List<RecommendedFormation> recommendations) {

        List<RecommendedFormation> diversified = new ArrayList<>();
        List<RecommendedFormation> remaining = new ArrayList<>(recommendations);

        String lastCategory = null;

        while (!remaining.isEmpty()) {

                int selectedIndex = -1;

                // Chercher d'abord une formation d'une autre catégorie
                for (int i = 0; i < remaining.size(); i++) {
                String category = remaining.get(i).getCategory();

                if (!Objects.equals(category, lastCategory)) {
                        selectedIndex = i;
                        break;
                }
                }

                // Si aucune autre catégorie n'est disponible
                if (selectedIndex == -1) {
                selectedIndex = 0;
                }

                RecommendedFormation selected = remaining.remove(selectedIndex);

                diversified.add(selected);
                lastCategory = selected.getCategory();
        }

        return diversified;
        }

}