package com.recoia.interaction_service.controller;

import com.recoia.interaction_service.entity.Interaction;
import com.recoia.interaction_service.service.InteractionService;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/interactions")
@CrossOrigin(origins = "*")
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
}
