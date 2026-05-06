package com.mydailymov.integration;

import com.mydailymov.model.DTO.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.*;

import static org.junit.jupiter.api.Assertions.*;

class MovTypeIntegrationTest extends BaseIntegrationTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    private String url(String path) {
        return "http://localhost:" + port + path;
    }

    // 🔹 helper: crea classification SIEMPRE
    private Long createClassification() {
        CreateMovClassificationRequest request = new CreateMovClassificationRequest();
        request.setName("CLASS_" + System.currentTimeMillis());

        ResponseEntity<MovClassificationResponse> response = restTemplate.postForEntity(
                url("/api/movclassifications"),
                request,
                MovClassificationResponse.class
        );

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        return response.getBody().getId();
    }

    @Test
    void shouldCreateMovType() {

        Long classificationId = createClassification();

        CreateMovTypeRequest request = new CreateMovTypeRequest();
        request.setName("EXPENSE_" + System.currentTimeMillis());
        request.setClassificationId(classificationId);

        ResponseEntity<MovTypeResponse> response = restTemplate.postForEntity(
                url("/api/movtypes"),
                request,
                MovTypeResponse.class
        );

        assertEquals(HttpStatus.CREATED, response.getStatusCode());

        assertNotNull(response.getBody());
        assertNotNull(response.getBody().getId());
        assertEquals(request.getName(), response.getBody().getName());
    }

    @Test
    void shouldFailWhenNameIsBlank() {

        Long classificationId = createClassification();

        CreateMovTypeRequest request = new CreateMovTypeRequest();
        request.setName("");
        request.setClassificationId(classificationId);

        ResponseEntity<ErrorResponse> response = restTemplate.postForEntity(
                url("/api/movtypes"),
                request,
                ErrorResponse.class
        );

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals("REQUIRED_FIELDS", response.getBody().getCode());
    }

    @Test
    void shouldUpdateMovType() {

        Long classificationId = createClassification();

        // 1. Crear
        CreateMovTypeRequest create = new CreateMovTypeRequest();
        create.setName("INITIAL_" + System.currentTimeMillis());
        create.setClassificationId(classificationId);

        ResponseEntity<MovTypeResponse> created = restTemplate.postForEntity(
                url("/api/movtypes"),
                create,
                MovTypeResponse.class
        );

        Long id = created.getBody().getId();

        // 2. Actualizar
        CreateMovTypeRequest update = new CreateMovTypeRequest();
        update.setName("UPDATED_" + System.currentTimeMillis());
        update.setClassificationId(classificationId);

        HttpEntity<CreateMovTypeRequest> request = new HttpEntity<>(update);

        ResponseEntity<MovTypeResponse> response = restTemplate.exchange(
                url("/api/movtypes/" + id),
                HttpMethod.PUT,
                request,
                MovTypeResponse.class
        );

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(update.getName(), response.getBody().getName());
    }

    @Test
    void shouldDeleteMovType() {

        Long classificationId = createClassification();

        // 1. Crear
        CreateMovTypeRequest create = new CreateMovTypeRequest();
        create.setName("DELETE_" + System.currentTimeMillis());
        create.setClassificationId(classificationId);

        ResponseEntity<MovTypeResponse> created = restTemplate.postForEntity(
                url("/api/movtypes"),
                create,
                MovTypeResponse.class
        );

        Long id = created.getBody().getId();

        // 2. Eliminar
        ResponseEntity<Void> delete = restTemplate.exchange(
                url("/api/movtypes/" + id),
                HttpMethod.DELETE,
                null,
                Void.class
        );

        assertEquals(HttpStatus.NO_CONTENT, delete.getStatusCode());

        // 3. Validar que ya no existe
        ResponseEntity<ErrorResponse> get = restTemplate.getForEntity(
                url("/api/movtypes/" + id),
                ErrorResponse.class
        );

        assertEquals(HttpStatus.NOT_FOUND, get.getStatusCode());
        assertEquals("MOVTYPE_NOT_FOUND", get.getBody().getCode());
    }
}