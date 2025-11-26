package com.zk.urlshortener.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import com.zk.urlshortener.database.MockURLDatabase;
import com.zk.urlshortener.database.URLDatabase;
import com.zk.urlshortener.util.CodeGenerator;

public class URLServiceTest {
    @Test
    void testShortenAndResolve() {
        CodeGenerator generator = new CodeGenerator(CodeGenerator.BASE_64_SHUFFLED_CHARSET);
        URLDatabase db = new MockURLDatabase();

        URLService service = new URLService(generator, db);

        String code = service.shorten("https://example.com");
        assertNotNull(code);

        String original = service.resolve(code);
        assertEquals("https://example.com", original);
    }

    @Test
    void testIllegalArgument() {
        CodeGenerator generator = new CodeGenerator(CodeGenerator.BASE_64_SHUFFLED_CHARSET);
        URLDatabase db = new MockURLDatabase();

        URLService service = new URLService(generator, db);

        assertThrows(IllegalArgumentException.class, () -> {
            service.shorten(null);
        });

        assertThrows(IllegalArgumentException.class, () -> {
            service.shorten("");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            service.resolve(null);
        });

        assertThrows(IllegalArgumentException.class, () -> {
            service.resolve("");
        });
    }
}
