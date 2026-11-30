package com.recoia.interaction_service.service;

import com.recoia.interaction_service.entity.Interaction;
import com.recoia.interaction_service.repository.InteractionRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InteractionService {

    private final InteractionRepository interactionRepository;

    public InteractionService(InteractionRepository interactionRepository) {
        this.interactionRepository = interactionRepository;
    }

    // Enregistrer une interaction
    public Interaction createInteraction(Interaction interaction) {
        return interactionRepository.save(interaction);
    }

    // Récupérer toutes les interactions
    public List<Interaction> getAllInteractions() {
        return interactionRepository.findAll();
    }

    // Récupérer les interactions d'un étudiant
    public List<Interaction> getStudentInteractions(Long studentId) {
        return interactionRepository.findByStudentId(studentId);
    }

    // Récupérer les interactions d'une formation
    public List<Interaction> getFormationInteractions(Long formationId) {
        return interactionRepository.findByFormationId(formationId);
    }

    // Récupérer les favoris d'un étudiant
    public List<Interaction> getStudentFavorites(Long studentId) {
        return interactionRepository.findByStudentIdAndType(
                studentId, "FAVORITE"
        );
    }

    // Supprimer une interaction
    public void deleteInteraction(Long id) {
        interactionRepository.deleteById(id);
    }
}
