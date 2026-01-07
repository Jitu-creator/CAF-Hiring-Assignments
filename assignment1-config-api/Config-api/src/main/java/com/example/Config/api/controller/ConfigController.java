package com.example.Config.api.controller;

import com.example.Config.api.service.ConfigService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class ConfigController {

    private final ConfigService service;

    public ConfigController(ConfigService service) {
        this.service = service;
    }

    @GetMapping("/config")
    public Map<String, Object> getConfig(@RequestParam String section) {
        return service.getSection(section);
    }
}

