package com.recoia.recommendation_service.client;

import com.recoia.recommendation_service.dto.FormationDTO;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;

@Component
public class CatalogClient {

    private final RestClient restClient;

    public CatalogClient(RestClient.Builder builder) {
        this.restClient = builder
                .baseUrl("http://localhost:8082")
                .build();
    }

    public List<FormationDTO> getAllFormations() {

        FormationDTO[] formations = restClient.get()
                .uri("/api/formations")
                .retrieve()
                .body(FormationDTO[].class);

        return formations == null
                ? List.of()
                : List.of(formations);
    }
}
