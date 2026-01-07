package com.example.kvstore;

import com.example.kvstore.service.KeyValueService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KeyValueServiceTest {

    private final KeyValueService service = new KeyValueService();

    @Test
    void testPutAndGet() {
        service.put("key1", "value1", 0);
        assertEquals("value1", service.get("key1"));
    }

    @Test
    void testExpiry() throws InterruptedException {
        service.put("temp", "123", 1);
        Thread.sleep(1100);
        assertThrows(RuntimeException.class, () -> service.get("temp"));
    }
}
