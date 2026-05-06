package com.mydailymov.integration;

import com.mydailymov.model.DTO.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.*;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class MovDailyIntegrationTest extends BaseIntegrationTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    private String url(String path) {
        return "http://localhost:" + port + path;
    }

    // 🔹 helper: crear classification
    private Long createClassification() {
        CreateMovClassificationRequest request = new CreateMovClassificationRequest();
        request.setName("Food_" + System.currentTimeMillis());

        ResponseEntity<MovClassificationResponse> response =
                restTemplate.postForEntity(url("/api/movclassifications"), request, MovClassificationResponse.class);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        return response.getBody().getId();
    }

    // 🔹 helper: crear movtype
    private Long createMovType(Long classificationId) {
        CreateMovTypeRequest request = new CreateMovTypeRequest();
        request.setName("EXPENSE_" + System.currentTimeMillis());
        request.setClassificationId(classificationId);

        ResponseEntity<MovTypeResponse> response =
                restTemplate.postForEntity(url("/api/movtypes"), request, MovTypeResponse.class);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        return response.getBody().getId();
    }

    @Test
    void shouldCreateMovement() {

        // 1. Crear dependencia
        Long classificationId = createClassification();
        Long movTypeId = createMovType(classificationId);

        // 2. Crear movimiento
        CreateDailyMovRequest request = new CreateDailyMovRequest();
        request.setAmount(200.0);
        request.setDescription("Dinner test");
        request.setMovTypeId(movTypeId);

        ResponseEntity<DailyMovResponse> response =
                restTemplate.postForEntity(url("/api/dailymov"), request, DailyMovResponse.class);

        // 🔥 VALIDACIONES REALES
        assertEquals(HttpStatus.CREATED, response.getStatusCode());

        assertNotNull(response.getBody());
        assertNotNull(response.getBody().getId());

        assertEquals(request.getAmount(), response.getBody().getAmount());
        assertEquals(request.getDescription(), response.getBody().getDescription());
    }
}