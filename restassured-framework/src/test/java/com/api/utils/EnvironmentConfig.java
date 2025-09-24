package com.api.utils;

import java.io.FileInputStream;
import java.util.Properties;

public class EnvironmentConfig {

    private static Properties props = new Properties();

    static {
        try {
            String env = new FileInputStream("src/test/resources/config/config.properties")
                    .readAllBytes().toString().split("=")[1].trim();
            FileInputStream file = new FileInputStream("src/test/resources/config/env/" + env + ".properties");
            props.load(file);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load environment properties: " + e.getMessage());
        }
    }

    public static String getProperty(String key) {
        return props.getProperty(key);
    }
}
