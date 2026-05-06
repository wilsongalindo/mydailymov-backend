package com.mydailymov.integration;

import com.mydailymov.model.DTO.AuthResponse;
import com.mydailymov.model.DTO.ErrorResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.*;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class AuthIntegrationTest extends BaseIntegrationTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    private String url(String path) {
        return "http://localhost:" + port + path;
    }

    @Test
    void shouldRegisterAndLogin() {

        String email = "user_" + System.currentTimeMillis() + "@test.com";

        Map<String, String> user = Map.of(
                "username", email,
                "password", "Test1234!"
        );

        // REGISTER
        ResponseEntity<AuthResponse> register = restTemplate.postForEntity(
                url("/auth/register"),
                user,
                AuthResponse.class
        );

        assertEquals(HttpStatus.CREATED, register.getStatusCode(),
                "Register failed: " + register.getBody());

        assertNotNull(register.getBody());
        assertEquals(email, register.getBody().getUsername());

        // LOGIN
        ResponseEntity<AuthResponse> login = restTemplate.postForEntity(
                url("/auth/login"),
                user,
                AuthResponse.class
        );

        assertEquals(HttpStatus.OK, login.getStatusCode(),
                "Login failed: " + login.getBody());

        assertNotNull(login.getBody());
        assertEquals(email, login.getBody().getUsername());
        assertNotNull(login.getBody().getToken());
        assertFalse(login.getBody().getToken().isBlank());
    }

    @Test
    void shouldFailRegisterWithInvalidEmail() {

        Map<String, String> user = Map.of(
                "username", "invalid-email",
                "password", "Test1234!"
        );

        ResponseEntity<ErrorResponse> response = restTemplate.postForEntity(
                url("/auth/register"),
                user,
                ErrorResponse.class
        );

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());

        assertNotNull(response.getBody());
        assertEquals("INVALID_EMAIL", response.getBody().getCode());
        assertEquals("Invalid email format", response.getBody().getMessage());
        assertNotNull(response.getBody().getTimestamp()); // 👈 nuevo
    }
}