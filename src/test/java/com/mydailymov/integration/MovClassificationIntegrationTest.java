package com.mydailymov.integration;

import com.mydailymov.model.DTO.CreateMovClassificationRequest;
import com.mydailymov.model.DTO.MovClassificationResponse;
import com.mydailymov.model.DTO.ErrorResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.*;

import static org.junit.jupiter.api.Assertions.*;

class MovClassificationIntegrationTest extends BaseIntegrationTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    private String url(String path) {
        return "http://localhost:" + port + path;
    }

    @Test
    void shouldCreateClassification() {

        CreateMovClassificationRequest request = new CreateMovClassificationRequest();
        request.setName("Food_" + System.currentTimeMillis());

        ResponseEntity<MovClassificationResponse> response = restTemplate.postForEntity(
                url("/api/movclassifications"),
                request,
                MovClassificationResponse.class
        );

        assertEquals(HttpStatus.CREATED, response.getStatusCode());

        assertNotNull(response.getBody());
        assertNotNull(response.getBody().getId());
        assertEquals(request.getName(), response.getBody().getName());
    }

    @Test
    void shouldFailWhenNameIsBlank() {

        CreateMovClassificationRequest request = new CreateMovClassificationRequest();
        request.setName("");

        ResponseEntity<ErrorResponse> response = restTemplate.postForEntity(
                url("/api/movclassifications"),
                request,
                ErrorResponse.class
        );

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals("REQUIRED_FIELDS", response.getBody().getCode());
    }

    @Test
    void shouldGetClassificationById() {

        // 1. Crear
        CreateMovClassificationRequest request = new CreateMovClassificationRequest();
        request.setName("Get_" + System.currentTimeMillis());

        ResponseEntity<MovClassificationResponse> created = restTemplate.postForEntity(
                url("/api/movclassifications"),
                request,
                MovClassificationResponse.class
        );

        Long id = created.getBody().getId();

        // 2. Obtener
        ResponseEntity<MovClassificationResponse> response = restTemplate.getForEntity(
                url("/api/movclassifications/" + id),
                MovClassificationResponse.class
        );

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(id, response.getBody().getId());
    }

    @Test
    void shouldDeleteClassification() {

        // 1. Crear
        CreateMovClassificationRequest request = new CreateMovClassificationRequest();
        request.setName("Delete_" + System.currentTimeMillis());

        ResponseEntity<MovClassificationResponse> created = restTemplate.postForEntity(
                url("/api/movclassifications"),
                request,
                MovClassificationResponse.class
        );

        Long id = created.getBody().getId();

        // 2. Eliminar
        ResponseEntity<Void> delete = restTemplate.exchange(
                url("/api/movclassifications/" + id),
                HttpMethod.DELETE,
                null,
                Void.class
        );

        assertEquals(HttpStatus.NO_CONTENT, delete.getStatusCode());

        // 3. Validar que no existe
        ResponseEntity<ErrorResponse> response = restTemplate.getForEntity(
                url("/api/movclassifications/" + id),
                ErrorResponse.class
        );

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertEquals("CLASSIFICATION_NOT_FOUND", response.getBody().getCode());
    }
}