package com.example.Config.api.parser;

import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.*;

@Component
public class ConfigFileParser {

    public Map<String, Map<String, Object>> parse(String fileName) throws IOException {

        InputStream is = getClass().getClassLoader().getResourceAsStream(fileName);

        if (is == null) {
            throw new IOException("Config file not found in classpath: " + fileName);
        }

        Map<String, Map<String, Object>> configMap = new HashMap<>();
        BufferedReader reader = new BufferedReader(new InputStreamReader(is));

        String currentSection = null;
        String line;

        while ((line = reader.readLine()) != null) {
            line = line.trim();
            if (line.isEmpty()) continue;

            if (!line.contains("=")) {
                // Section
                currentSection = line;
                configMap.put(currentSection, new HashMap<>());
            } else {
                // Key=Value
                String[] parts = line.split("=", 2);
                String key = parts[0].trim();
                String value = parts[1].trim();

                Object finalValue;
                if (value.contains(",")) {
                    finalValue = Arrays.stream(value.split(","))
                            .map(String::trim)
                            .toList();
                } else {
                    finalValue = value;
                }

                configMap.get(currentSection).put(key, finalValue);
            }
        }
        return configMap;
    }
}
