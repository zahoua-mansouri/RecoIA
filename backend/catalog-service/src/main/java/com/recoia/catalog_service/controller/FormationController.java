package com.recoia.catalog_service.controller;

import com.recoia.catalog_service.entity.Formation;
import com.recoia.catalog_service.service.FormationService;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/formations")
@CrossOrigin(origins = "*")
public class FormationController {

    private final FormationService formationService;

    public FormationController(FormationService formationService) {
        this.formationService = formationService;
    }

    // Ajouter une formation
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Formation createFormation(@Valid @RequestBody Formation formation) {
        return formationService.createFormation(formation);
    }

    // Récupérer toutes les formations
    @GetMapping
    public List<Formation> getAllFormations() {
        return formationService.getAllFormations();
    }

    // Récupérer une formation par ID
    @GetMapping("/{id}")
    public Formation getFormationById(@PathVariable Long id) {
        return formationService.getFormationById(id);
    }

    // Modifier une formation
    @PutMapping("/{id}")
    public Formation updateFormation(
            @PathVariable Long id,
            @Valid @RequestBody Formation formation) {
        return formationService.updateFormation(id, formation);
    }

    // Supprimer une formation
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteFormation(@PathVariable Long id) {
        formationService.deleteFormation(id);
    }

    // Filtrer par catégorie
    @GetMapping("/category/{category}")
    public List<Formation> getByCategory(@PathVariable String category) {
        return formationService.getByCategory(category);
    }

    // Filtrer par niveau
    @GetMapping("/level/{level}")
    public List<Formation> getByLevel(@PathVariable String level) {
        return formationService.getByLevel(level);
    }

    // Filtrer par format
    @GetMapping("/format/{format}")
    public List<Formation> getByFormat(@PathVariable String format) {
        return formationService.getByFormat(format);
    }

    // Rechercher par titre
    @GetMapping("/search")
    public List<Formation> searchByTitle(@RequestParam String title) {
        return formationService.searchByTitle(title);
    }
}
