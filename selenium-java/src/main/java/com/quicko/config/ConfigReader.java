package com.quicko.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class ConfigReader {

    private static final Properties PROPERTIES = new Properties();

    static {
        try (InputStream input = ConfigReader.class.getClassLoader()
                .getResourceAsStream("config.properties")) {
            if (input == null) {
                throw new IllegalStateException("config.properties not found on classpath");
            }
            PROPERTIES.load(input);
        } catch (IOException e) {
            throw new IllegalStateException("Failed to load config.properties", e);
        }
    }

    private ConfigReader() {
    }

    public static String getBaseUrl() {
        String override = System.getProperty("base.url");
        if (override != null && !override.isBlank()) {
            return override;
        }
        String envOverride = System.getenv("BASE_URL");
        if (envOverride != null && !envOverride.isBlank()) {
            return envOverride;
        }
        return PROPERTIES.getProperty("base.url");
    }
}
