
package com.prajwal.snapdeal.utils;

import java.io.InputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private static final Properties properties = new Properties();

    // Load configuration file
    static {

        try (InputStream input = ConfigReader.class.getClassLoader().getResourceAsStream("config.properties")) {

            if (input == null) {

                throw new IllegalStateException("config.properties file not found");
            }

            properties.load(input);

            System.out.println("Configuration loaded successfully!");

        } catch (IOException e) {

            throw new RuntimeException("Failed to load configuration file", e);
        }
    }

    // Retrieve String values
    public static String getProperty(String key) {

        String value = System.getProperty(key, properties.getProperty(key));

        if (value == null || value.trim().isEmpty()) {

            throw new IllegalArgumentException("Configuration property not found: " + key);
        }

        return value.trim();
    }

    // Retrieve integer values
    public static int getIntProperty(String key) {

        return Integer.parseInt(getProperty(key));
    }

    // Retrieve boolean values
    public static boolean getBooleanProperty(String key) {

        String value = getProperty(key);

        if (!value.equalsIgnoreCase("true") && !value.equalsIgnoreCase("false")) {

            throw new IllegalArgumentException("Invalid boolean value for: " + key);
        }

        return Boolean.parseBoolean(value);
    }
}