package com.mydailymov.security;

import com.mydailymov.config.JwtConfig;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Base64;
import java.util.Date;

@Component
public class JwtUtil {

    private final SecretKey secretKey;
    private final long expiration;

    public JwtUtil(JwtConfig config) {

        if (config.getSecret() == null || config.getSecret().isBlank()) {
            throw new IllegalStateException("JWT secret is not configured");
        }

        byte[] keyBytes;
        try {
            keyBytes = Base64.getDecoder().decode(config.getSecret());
            //keyBytes = "dummy_dummy_dummy_dummy_dummy_dummy".getBytes();
        } catch (IllegalArgumentException e) {
            throw new IllegalStateException("JWT secret is not valid Base64");
        }

        if (keyBytes.length < 32) {
            throw new IllegalStateException("JWT secret must be at least 256 bits (32 bytes)");
        }

        this.secretKey = Keys.hmacShaKeyFor(keyBytes);
        this.expiration = config.getExpiration();
    }

    public String generateToken(String username) {
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + expiration))
                .signWith(secretKey)
                .compact();
    }

    public String extractUsername(String token) {
        return extractAllClaims(token).getSubject();
    }

    public Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(secretKey)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    public boolean validateToken(String token, String username) {
        try {
            Claims claims = extractAllClaims(token);
            return username.equals(claims.getSubject()) &&
                    claims.getExpiration().after(new Date());
        } catch (JwtException e) {
            return false;
        }
    }
}