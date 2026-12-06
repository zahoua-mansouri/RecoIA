
package com.recoia.interaction_service.repository;

import com.recoia.interaction_service.entity.Interaction;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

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

    // Nombre total d'interactions d'un type
    long countByType(String type);

    // Classement des formations par nombre de consultations
    @Query("""
        SELECT i.formationId, COUNT(i.id)
        FROM Interaction i
        WHERE i.type = :type
        GROUP BY i.formationId
        ORDER BY COUNT(i.id) DESC
    """)
    List<Object[]> findMostConsultedFormations(
            @Param("type") String type
    );
}
