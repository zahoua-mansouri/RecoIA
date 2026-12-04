package com.recoia.catalog_service.controller;

import java.io.IOException;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.recoia.catalog_service.entity.Formation;
import com.recoia.catalog_service.service.FormationImportService;

@RestController
@RequestMapping("/api/formations/import")
public class FormationImportController {

    private final FormationImportService importService;

    public FormationImportController(FormationImportService importService) {
        this.importService = importService;
    }

    // Importation CSV
    @PostMapping(
        value = "/csv",
        consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    @ResponseStatus(HttpStatus.CREATED)
    public List<Formation> importCSV(
            @RequestParam("file") MultipartFile file) throws IOException {

        return importService.importCSV(file);
    }

    // Importation JSON
    @PostMapping(
        value = "/json",
        consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    @ResponseStatus(HttpStatus.CREATED)
    public List<Formation> importJSON(
            @RequestParam("file") MultipartFile file) throws IOException {

        return importService.importJSON(file);
    }
}
