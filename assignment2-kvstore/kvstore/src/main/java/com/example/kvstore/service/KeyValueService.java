package com.example.kvstore.service;

import com.example.kvstore.exception.KeyNotFoundException;
import com.example.kvstore.model.ValueWrapper;
import org.springframework.stereotype.Service;

import java.util.concurrent.ConcurrentHashMap;

@Service
public class KeyValueService {

    private final ConcurrentHashMap<String, ValueWrapper> store = new ConcurrentHashMap<>();

    public void put(String key, String value, long ttl) {
        store.put(key, new ValueWrapper(value, ttl));
    }

    public String get(String key) {
        ValueWrapper wrapper = store.get(key);

        if (wrapper == null || wrapper.isExpired()) {
            store.remove(key);
            throw new KeyNotFoundException("Key not found or expired: " + key);
        }
        return wrapper.getValue();
    }

    public void delete(String key) {
        store.remove(key);
    }
}

