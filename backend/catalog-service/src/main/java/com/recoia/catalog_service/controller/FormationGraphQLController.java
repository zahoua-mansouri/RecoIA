package com.recoia.catalog_service.controller;

import com.recoia.catalog_service.entity.Formation;
import com.recoia.catalog_service.service.FormationService;

import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class FormationGraphQLController {

    private final FormationService formationService;

    public FormationGraphQLController(FormationService formationService) {
        this.formationService = formationService;
    }

    // Récupérer toutes les formations
    @QueryMapping
    public List<Formation> formations() {
        return formationService.getAllFormations();
    }

    // Récupérer une formation par son ID
    @QueryMapping
    public Formation formationById(@Argument Long id) {
        return formationService.getFormationById(id);
    }

    // Filtrer les formations par catégorie
    @QueryMapping
    public List<Formation> formationsByCategory(@Argument String category) {
        return formationService.getFormationsByCategory(category);
    }
}
