package com.recoia.interaction_service.repository;

import com.recoia.interaction_service.entity.Interaction;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface InteractionRepository
        extends JpaRepository<Interaction, Long> {

    // Toutes les interactions d'un étudiant
    List<Interaction> findByStudentId(Long studentId);

    // Toutes les interactions concernant une formation
    List<Interaction> findByFormationId(Long formationId);

    // Interactions d'un étudiant pour une formation
    List<Interaction> findByStudentIdAndFormationId(
            Long studentId,
            Long formationId
    );

    // Favoris d'un étudiant
    List<Interaction> findByStudentIdAndType(
            Long studentId,
            String type
    );

    long countByType(String type);
}
