package com.mydailymov.util;

import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.security.SecureRandom;
import java.util.Base64;

public class JwtKeyGenerator {

    public static void main(String[] args) {
        /*byte[] key = new byte[32]; // 256 bits
        new SecureRandom().nextBytes(key);

        String base64Key = Base64.getEncoder().encodeToString(key);
        System.out.println(base64Key);*/
        SecretKey key = Keys.secretKeyFor(SignatureAlgorithm.HS256); // Genera una clave segura
        String base64Key = java.util.Base64.getEncoder().encodeToString(key.getEncoded());
        System.out.println("Clave secreta en Base64: " + base64Key);
        /*System.out.println(
                java.util.Base64.getEncoder().encodeToString(
                        io.jsonwebtoken.security.Keys
                                .secretKeyFor(io.jsonwebtoken.SignatureAlgorithm.HS256)
                                .getEncoded()
                )
        );*/
    }
}