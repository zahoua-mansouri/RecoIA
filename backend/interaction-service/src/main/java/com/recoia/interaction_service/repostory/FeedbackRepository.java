
package com.recoia.interaction_service.repository;

import com.recoia.interaction_service.entity.Feedback;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FeedbackRepository
        extends JpaRepository<Feedback, Long> {

    // Tous les feedbacks d'un étudiant
    List<Feedback> findByStudentId(Long studentId);

    // Feedbacks concernant une formation
    List<Feedback> findByFormationId(Long formationId);

    // Feedbacks selon la décision
    List<Feedback> findByDecision(String decision);

    // Feedbacks d'un étudiant pour une formation
    List<Feedback> findByStudentIdAndFormationId(
            Long studentId,
            Long formationId
    );
}
