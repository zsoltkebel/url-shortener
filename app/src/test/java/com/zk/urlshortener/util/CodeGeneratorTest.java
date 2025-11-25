package com.zk.urlshortener.util;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CodeGeneratorTest {
    @Test
    void testInvalidCharset() {
        assertThrows(IllegalArgumentException.class, () -> {
            new CodeGenerator(null);
        });

        assertThrows(IllegalArgumentException.class, () -> {
            new CodeGenerator(new char[0]);
        });
    }

    @Test
    void testBase2Encoding() {
        CodeGenerator generator = new CodeGenerator(CodeGenerator.BASE_2_CHARSET);

        assertEquals("0", generator.encode(0));
        assertEquals("111101", generator.encode(61));
        assertEquals("1001001100101100000001011011101010", generator.encode(9876543210L));
    }

    @Test
    void testBase62Encoding() {
        CodeGenerator generator = new CodeGenerator(CodeGenerator.BASE_64_CHARSET);

        assertEquals("0", generator.encode(0));
        assertEquals("z", generator.encode(61));
        assertEquals("AmOy42", generator.encode(9876543210L));
    }

    @Test
    void testBase62ShuffledEncoding() {
        CodeGenerator generator = new CodeGenerator(CodeGenerator.BASE_64_SHUFFLED_CHARSET);

        assertEquals("b", generator.encode(0));
        assertEquals("J", generator.encode(61));
        assertEquals("yeYSA0", generator.encode(9876543210L));
    }

    @Test
    void testCustomCharsetEncoding() {
        CodeGenerator generator = new CodeGenerator("ABC".toCharArray());

        assertEquals("A", generator.encode(0));
        assertEquals("BB", generator.encode(4));
        assertEquals("CCBBBBACCBBABABACACAA", generator.encode(9876543210L));
    }

    @Test
    void testBase2Decoding() {
        CodeGenerator generator = new CodeGenerator(CodeGenerator.BASE_2_CHARSET);

        assertEquals(0, generator.decode("0"));
        assertEquals(61, generator.decode("111101"));
        assertEquals(9876543210L, generator.decode("1001001100101100000001011011101010"));
    }

    @Test
    void testBase62Decoding() {
        CodeGenerator generator = new CodeGenerator(CodeGenerator.BASE_64_CHARSET);

        assertEquals(0, generator.decode("0"));
        assertEquals(61, generator.decode("z"));
        assertEquals(9876543210L, generator.decode("AmOy42"));
    }

    @Test
    void testBase62ShuffledDecoding() {
        CodeGenerator generator = new CodeGenerator(CodeGenerator.BASE_64_SHUFFLED_CHARSET);

        assertEquals(0, generator.decode("b"));
        assertEquals(61, generator.decode("J"));
        assertEquals(9876543210L, generator.decode("yeYSA0"));
    }

    @Test
    void testCustomCharsetDecoding() {
        CodeGenerator generator = new CodeGenerator("ABC".toCharArray());

        assertEquals(0, generator.decode("A"));
        assertEquals(4, generator.decode("BB"));
        assertEquals(9876543210L, generator.decode("CCBBBBACCBBABABACACAA"));
    }
}
