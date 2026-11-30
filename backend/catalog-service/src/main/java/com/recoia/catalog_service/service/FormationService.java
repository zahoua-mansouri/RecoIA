package com.recoia.catalog_service.service;

import com.recoia.catalog_service.entity.Formation;
import com.recoia.catalog_service.repository.FormationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FormationService {

    private final FormationRepository formationRepository;

    public FormationService(FormationRepository formationRepository) {
        this.formationRepository = formationRepository;
    }

    // Ajouter une formation
    public Formation createFormation(Formation formation) {
        return formationRepository.save(formation);
    }

    // Récupérer toutes les formations
    public List<Formation> getAllFormations() {
        return formationRepository.findAll();
    }

    // Récupérer une formation par son ID
    public Formation getFormationById(Long id) {
        return formationRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Formation introuvable avec l'ID : " + id));
    }

    // Modifier une formation
    public Formation updateFormation(Long id, Formation updatedFormation) {
        Formation existing = getFormationById(id);

        existing.setTitle(updatedFormation.getTitle());
        existing.setDescription(updatedFormation.getDescription());
        existing.setCategory(updatedFormation.getCategory());
        existing.setLevel(updatedFormation.getLevel());
        existing.setSkills(updatedFormation.getSkills());
        existing.setDurationHours(updatedFormation.getDurationHours());
        existing.setFormat(updatedFormation.getFormat());
        existing.setPrice(updatedFormation.getPrice());
        existing.setImageUrl(updatedFormation.getImageUrl());
        existing.setVideoUrl(updatedFormation.getVideoUrl());
        existing.setRegistrationUrl(updatedFormation.getRegistrationUrl());

        return formationRepository.save(existing);
    }

    // Supprimer une formation
    public void deleteFormation(Long id) {
        Formation formation = getFormationById(id);
        formationRepository.delete(formation);
    }

    // Rechercher par catégorie
    public List<Formation> getByCategory(String category) {
        return formationRepository.findByCategoryIgnoreCase(category);
    }

    // Rechercher par niveau
    public List<Formation> getByLevel(String level) {
        return formationRepository.findByLevelIgnoreCase(level);
    }

    // Rechercher par format
    public List<Formation> getByFormat(String format) {
        return formationRepository.findByFormatIgnoreCase(format);
    }

    // Rechercher par titre
    public List<Formation> searchByTitle(String title) {
        return formationRepository.findByTitleContainingIgnoreCase(title);
    }

    //recherche par categogy
    public List<Formation> getFormationsByCategory(String category) {
        return formationRepository.findByCategoryIgnoreCase(category);
    }
}
