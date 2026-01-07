package com.example.kvstore.model;

public class ValueWrapper {

    private final String value;
    private final long expiryTime; // -1 means no expiry

    public ValueWrapper(String value, long ttlSeconds) {
        this.value = value;
        this.expiryTime = ttlSeconds > 0
                ? System.currentTimeMillis() + ttlSeconds * 1000
                : -1;
    }

    public String getValue() {
        return value;
    }

    public boolean isExpired() {
        return expiryTime != -1 && System.currentTimeMillis() > expiryTime;
    }
}

