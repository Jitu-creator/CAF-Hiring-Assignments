package com.example.Config.api.service;

import com.example.Config.api.exception.SectionNotFoundException;
import com.example.Config.api.parser.ConfigFileParser;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.Map;

@Service
public class ConfigService {

    private final ConfigFileParser parser;
    private Map<String, Map<String, Object>> configData;

    public ConfigService(ConfigFileParser parser) {
        this.parser = parser;
    }

    @PostConstruct
    public void loadConfig() throws IOException {
        this.configData = parser.parse("config.txt");
    }

    public Map<String, Object> getSection(String section) {
        Map<String, Object> sectionData = configData.get(section);
        if (sectionData == null) {
            throw new SectionNotFoundException("Section not found: " + section);
        }
        return sectionData;
    }
}
