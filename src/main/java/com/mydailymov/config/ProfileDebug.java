package com.mydailymov.config;

import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

@Component
public class ProfileDebug {

    public ProfileDebug(Environment env) {
        System.out.println("=================================");
        System.out.println("ACTIVE PROFILES: " + String.join(",", env.getActiveProfiles()));
        System.out.println("jwt.secret: " + String.join(",", env.getProperty("jwt.secret")));
        System.out.println("jwt.expiration: " + String.join(",", env.getProperty("jwt.expiration")));
        System.out.println("=================================");
    }
}