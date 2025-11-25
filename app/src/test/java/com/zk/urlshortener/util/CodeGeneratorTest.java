package com.zk.urlshortener.util;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CodeGeneratorTest {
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
}
