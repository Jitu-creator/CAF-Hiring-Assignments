package com.example.kvstore.controller;

import com.example.kvstore.service.KeyValueService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/store")
public class KeyValueController {

    private final KeyValueService service;

    public KeyValueController(KeyValueService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<String> put(
            @RequestParam String key,
            @RequestParam String value,
            @RequestParam(required = false, defaultValue = "0") long ttl
    ) {
        key = key.trim();
        service.put(key, value, ttl);
        return ResponseEntity.ok("Stored successfully");
    }

    @GetMapping
    public ResponseEntity<String> get(@RequestParam String key) {
        key = key.trim();
        return ResponseEntity.ok(service.get(key));
    }

    @DeleteMapping
    public ResponseEntity<String> delete(@RequestParam String key) {
        key = key.trim();
        service.delete(key);
        return ResponseEntity.ok("Deleted successfully");
    }
}
