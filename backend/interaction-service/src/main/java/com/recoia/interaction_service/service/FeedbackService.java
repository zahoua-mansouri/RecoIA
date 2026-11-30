package com.recoia.interaction_service.service;

import com.recoia.interaction_service.entity.Feedback;
import com.recoia.interaction_service.repository.FeedbackRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FeedbackService {

    private final FeedbackRepository feedbackRepository;

    public FeedbackService(FeedbackRepository feedbackRepository) {
        this.feedbackRepository = feedbackRepository;
    }

    // Enregistrer une décision
    public Feedback createFeedback(Feedback feedback) {

        if (!"ACCEPTED".equals(feedback.getDecision())
                && !"REJECTED".equals(feedback.getDecision())) {
            throw new IllegalArgumentException(
                    "La décision doit être ACCEPTED ou REJECTED."
            );
        }

        return feedbackRepository.save(feedback);
    }

    // Récupérer tous les feedbacks
    public List<Feedback> getAllFeedbacks() {
        return feedbackRepository.findAll();
    }

    // Feedbacks d'un étudiant
    public List<Feedback> getStudentFeedbacks(Long studentId) {
        return feedbackRepository.findByStudentId(studentId);
    }

    // Feedbacks d'une formation
    public List<Feedback> getFormationFeedbacks(Long formationId) {
        return feedbackRepository.findByFormationId(formationId);
    }

    // Supprimer un feedback
    public void deleteFeedback(Long id) {
        feedbackRepository.deleteById(id);
    }
}
