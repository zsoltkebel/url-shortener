package com.zk.urlshortener.util;

import java.util.HashMap;
import java.util.Map;

public class CodeGenerator {

    // Charsets
    public static final char[] BASE_2_CHARSET = "01".toCharArray();
    public static final char[] BASE_64_CHARSET = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz"
            .toCharArray();
    public static final char[] BASE_64_SHUFFLED_CHARSET = "b70aAtZhqEyHj6FGXwf4xWTVYPvklpiBLzRc8MQIDCm1u32geOKdUnr9oNs5SJ"
            .toCharArray();

    private final char[] charset;
    private final int base;
    private final Map<Character, Integer> decodeMap;
    
    public CodeGenerator(char[] charset) throws IllegalArgumentException {
        if (charset == null || charset.length == 0) {
            throw new IllegalArgumentException("Charset cannot be empty");
        }

        this.charset = charset;
        this.base = charset.length;
        this.decodeMap = new HashMap<>();

        for (int i = 0; i < charset.length; i++) {
            this.decodeMap.put(charset[i], i);
        }
    }

    public String encode(long number) {
        StringBuilder sb = new StringBuilder();
        do {
            sb.insert(0, charset[(int) (number % base)]);
            number /= base; // primitives are passed by value so won't change outer variable
        } while (number > 0);
        return sb.toString();
    }

    public long decode(String str) {
        long number = 0;
        for (int i = str.length() - 1; i >= 0; i--) {
            number += this.decodeMap.get(str.charAt(i)) * Math.pow(this.base, str.length() - i - 1);
        }
        return number;
    }
}
