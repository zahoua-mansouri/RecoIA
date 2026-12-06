package com.recoia.interaction_service.service;

import com.recoia.interaction_service.entity.Interaction;
import com.recoia.interaction_service.repository.InteractionRepository;

import java.util.ArrayList;
import com.recoia.interaction_service.dto.MostConsultedFormationDTO;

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

    // Les 5 formations les plus consultées
    public List<MostConsultedFormationDTO> getTop5MostConsultedFormations() {

        List<Object[]> results =
                interactionRepository.findMostConsultedFormations("VIEW");

        List<MostConsultedFormationDTO> topFormations = new ArrayList<>();

        for (Object[] result : results) {
            Long formationId = (Long) result[0];
            Long consultationCount = (Long) result[1];

            topFormations.add(
                    new MostConsultedFormationDTO(formationId, consultationCount)
            );

            if (topFormations.size() == 5) {
                break;
            }
        }

        return topFormations;
    }
}
