
package com.recoia.recommendation_service.client;

import java.util.List;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import com.recoia.recommendation_service.dto.FormationDTO;

@Component
public class CatalogClient {

    private final RestClient restClient;

    public CatalogClient(RestClient.Builder builder) {
        this.restClient = builder
                .baseUrl("http://localhost:8082")
                .build();
    }

    public List<FormationDTO> getAllFormations(String authorization) {

        FormationDTO[] formations = restClient.get()
                .uri("/api/formations")
                .header("Authorization", authorization)
                .retrieve()
                .body(FormationDTO[].class);

        return formations == null
                ? List.of()
                : List.of(formations);
    }
}
