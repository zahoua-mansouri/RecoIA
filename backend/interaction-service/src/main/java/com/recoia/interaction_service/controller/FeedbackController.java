package com.recoia.interaction_service.controller;

import com.recoia.interaction_service.entity.Feedback;
import com.recoia.interaction_service.service.FeedbackService;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/feedbacks")
@CrossOrigin(origins = "*")
public class FeedbackController {

    private final FeedbackService feedbackService;

    public FeedbackController(FeedbackService feedbackService) {
        this.feedbackService = feedbackService;
    }

    // Enregistrer une décision
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Feedback createFeedback(@RequestBody Feedback feedback) {
        return feedbackService.createFeedback(feedback);
    }

    // Tous les feedbacks
    @GetMapping
    public List<Feedback> getAllFeedbacks() {
        return feedbackService.getAllFeedbacks();
    }

    // Feedbacks d'un étudiant
    @GetMapping("/student/{studentId}")
    public List<Feedback> getStudentFeedbacks(
            @PathVariable Long studentId) {
        return feedbackService.getStudentFeedbacks(studentId);
    }

    // Feedbacks d'une formation
    @GetMapping("/formation/{formationId}")
    public List<Feedback> getFormationFeedbacks(
            @PathVariable Long formationId) {
        return feedbackService.getFormationFeedbacks(formationId);
    }

    // Supprimer un feedback
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteFeedback(@PathVariable Long id) {
        feedbackService.deleteFeedback(id);
    }
}
