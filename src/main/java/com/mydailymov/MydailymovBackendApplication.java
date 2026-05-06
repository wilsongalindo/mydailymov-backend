package com.mydailymov;

import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

import javax.crypto.SecretKey;

@SpringBootApplication
public class MydailymovBackendApplication {

	public static void main(String[] args) {

		SpringApplication.run(MydailymovBackendApplication.class, args);
		//SecretKey key = Keys.secretKeyFor(SignatureAlgorithm.HS256); // Genera una clave segura
		//String base64Key = java.util.Base64.getEncoder().encodeToString(key.getEncoded());
		//System.out.println("Clave secreta en Base64: " + base64Key);
	}

}
