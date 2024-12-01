package edu.bbte.idde.snim2308.config;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.io.IOException;

public class ConfigLoader {

    public static AppConfig loadConfig() {
        String profile = System.getenv("DAO_PROFILE"); // Get profile from environment variable
        String configFile = "config.json"; // Default config file for in-memory profile

        if ("prod".equalsIgnoreCase(profile)) {
            configFile = "config-prod.json"; // If profile is "prod", load the JDBC config
        }

        ObjectMapper objectMapper = new ObjectMapper();
        try (InputStream inputStream = Thread.currentThread().getContextClassLoader().getResourceAsStream(configFile)) {
            if (inputStream == null) {
                throw new ConfigLoadingException("Configuration file not found: " + configFile);
            }
            return objectMapper.readValue(inputStream, AppConfig.class);
        } catch (IOException e) {
            // Instead of throwing a generic RuntimeException, use a custom exception with more context.
            throw new ConfigLoadingException("Failed to load configuration file: " + configFile);
        }
    }
}