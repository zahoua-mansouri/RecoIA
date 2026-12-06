package com.recoia.interaction_service.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.web.bind.annotation.GetMapping;

import com.recoia.interaction_service.dto.MostConsultedFormationDTO;

import com.recoia.interaction_service.entity.Interaction;
import com.recoia.interaction_service.service.InteractionService;

@RestController
@RequestMapping("/api/interactions")
public class InteractionController {

    private final InteractionService interactionService;

    public InteractionController(InteractionService interactionService) {
        this.interactionService = interactionService;
    }

    // Enregistrer une interaction
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Interaction createInteraction(
            @RequestBody Interaction interaction) {
        return interactionService.createInteraction(interaction);
    }

    // Toutes les interactions
    @GetMapping
    public List<Interaction> getAllInteractions() {
        return interactionService.getAllInteractions();
    }

    // Interactions d'un étudiant
    @GetMapping("/student/{studentId}")
    public List<Interaction> getStudentInteractions(
            @PathVariable Long studentId) {
        return interactionService.getStudentInteractions(studentId);
    }

    // Favoris d'un étudiant
    @GetMapping("/student/{studentId}/favorites")
    public List<Interaction> getStudentFavorites(
            @PathVariable Long studentId) {
        return interactionService.getStudentFavorites(studentId);
    }

    // Interactions d'une formation
    @GetMapping("/formation/{formationId}")
    public List<Interaction> getFormationInteractions(
            @PathVariable Long formationId) {
        return interactionService.getFormationInteractions(formationId);
    }

    // Supprimer une interaction
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteInteraction(@PathVariable Long id) {
        interactionService.deleteInteraction(id);
    }

    // Les 5 formations les plus consultées
    @GetMapping("/most-consulted")
    public List<MostConsultedFormationDTO> getTop5MostConsultedFormations() {
        return interactionService.getTop5MostConsultedFormations();
    }

}
