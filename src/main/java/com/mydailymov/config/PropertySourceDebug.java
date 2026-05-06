package com.mydailymov.config;

import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.core.env.PropertySource;
import org.springframework.stereotype.Component;

@Component
public class PropertySourceDebug {

    private final ConfigurableEnvironment env;

    public PropertySourceDebug(ConfigurableEnvironment env) {
        this.env = env;
    }

    @EventListener(ApplicationReadyEvent.class)
    public void printSources() {

        System.out.println("=========== PROPERTY SOURCES ===========");

        for (PropertySource<?> ps : env.getPropertySources()) {

            Object value = ps.getProperty("jwt.secret");

            if (value != null) {
                System.out.println("FOUND jwt.secret in: " + ps.getName());
                System.out.println("VALUE: " + value);
                System.out.println("---------------------------------------");
            }
        }

        System.out.println("========================================");
    }
}