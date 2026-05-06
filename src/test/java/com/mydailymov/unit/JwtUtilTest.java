package com.mydailymov.unit;

import com.mydailymov.config.JwtConfig;
import com.mydailymov.security.JwtUtil;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Base64;

import static org.junit.jupiter.api.Assertions.*;

class JwtUtilTest {

    private JwtUtil jwtUtil;

    private static final String SECRET_BASE64 =
            Base64.getEncoder().encodeToString(
                    "test_secret_key_1234567890123456".getBytes()
            );

    @BeforeEach
    void setup() {
        JwtConfig config = new JwtConfig();
        config.setSecret(SECRET_BASE64);
        config.setExpiration(1000 * 60); // 1 minuto

        jwtUtil = new JwtUtil(config);
    }

    @Test
    void shouldGenerateAndValidateToken() {
        String username = "testuser";

        String token = jwtUtil.generateToken(username);

        assertNotNull(token);
        assertEquals(username, jwtUtil.extractUsername(token));
        assertTrue(jwtUtil.validateToken(token, username));
    }

    @Test
    void shouldFailWhenUsernameDoesNotMatch() {
        String token = jwtUtil.generateToken("user1");

        assertFalse(jwtUtil.validateToken(token, "user2"));
    }

    @Test
    void shouldFailWhenTokenIsTampered() {
        String username = "testuser";

        String token = jwtUtil.generateToken(username);

        String tampered = token + "abc";

        assertFalse(jwtUtil.validateToken(tampered, username));
    }

    @Test
    void shouldFailWhenTokenIsExpired() throws InterruptedException {

        JwtConfig shortConfig = new JwtConfig();
        shortConfig.setSecret(SECRET_BASE64);
        shortConfig.setExpiration(1); // 1 ms

        JwtUtil shortLivedJwt = new JwtUtil(shortConfig);

        String token = shortLivedJwt.generateToken("testuser");

        Thread.sleep(5);

        assertFalse(shortLivedJwt.validateToken(token, "testuser"));
    }
}