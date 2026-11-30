package com.recoia.catalog_service.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.MappingIterator;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.csv.CsvMapper;
import com.fasterxml.jackson.dataformat.csv.CsvSchema;

import com.recoia.catalog_service.entity.Formation;
import com.recoia.catalog_service.repository.FormationRepository;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class FormationImportService {

    private final FormationRepository formationRepository;
    private final ObjectMapper objectMapper;

    public FormationImportService(
            FormationRepository formationRepository,
            ObjectMapper objectMapper) {
        this.formationRepository = formationRepository;
        this.objectMapper = objectMapper;
    }

    // Importer les formations depuis un fichier CSV
    public List<Formation> importCSV(MultipartFile file) throws IOException {

        CsvMapper csvMapper = new CsvMapper();

        CsvSchema schema = CsvSchema.emptySchema().withHeader();

        MappingIterator<Formation> iterator =
                csvMapper.readerFor(Formation.class)
                        .with(schema)
                        .readValues(file.getInputStream());

        List<Formation> formations = iterator.readAll();

        return formationRepository.saveAll(formations);
    }

    // Importer les formations depuis un fichier JSON
    public List<Formation> importJSON(MultipartFile file) throws IOException {

        List<Formation> formations = objectMapper.readValue(
                file.getInputStream(),
                new TypeReference<List<Formation>>() {}
        );

        return formationRepository.saveAll(formations);
    }
}
