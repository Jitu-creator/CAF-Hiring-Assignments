package com.example.Config.api.service;

import com.example.Config.api.parser.ConfigFileParser;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class ConfigServiceTest {

    private ConfigFileParser parser;
    private ConfigService service;

    @BeforeEach
    void setup() throws IOException {
        parser = Mockito.mock(ConfigFileParser.class);

        Map<String, Map<String, Object>> mockData = new HashMap<>();
        Map<String, Object> orderConfig = new HashMap<>();
        orderConfig.put("broker", "https://orbroker.in");
        orderConfig.put("topic", List.of("test_os_topic_1", "test_os_topic_2"));
        mockData.put("Order Service", orderConfig);

        Mockito.when(parser.parse("config.txt")).thenReturn(mockData);
        service = new ConfigService(parser);
        service.loadConfig(); // simulate PostConstruct
    }

    @Test
    void testGetExistingSection() {
        Map<String, Object> result = service.getSection("Order Service");
        assertNotNull(result);
        assertEquals("https://orbroker.in", result.get("broker"));
        assertEquals(2, ((List<?>) result.get("topic")).size());
    }

    @Test
    void testGetNonExistingSection() {
        assertThrows(RuntimeException.class, () -> service.getSection("NonExistent"));
    }
}
