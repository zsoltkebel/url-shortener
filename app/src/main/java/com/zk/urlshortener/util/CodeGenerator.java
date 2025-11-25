package com.zk.urlshortener.util;

public class CodeGenerator {

    // Charsets
    public static final char[] BASE_2_CHARSET = "01".toCharArray();
    public static final char[] BASE_64_CHARSET = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz"
            .toCharArray();
    public static final char[] BASE_64_SHUFFLED_CHARSET = "b70aAtZhqEyHj6FGXwf4xWTVYPvklpiBLzRc8MQIDCm1u32geOKdUnr9oNs5SJ"
            .toCharArray();

    private final char[] charset;
    private final int base;

    public CodeGenerator(char[] charset) {
        this.charset = charset;
        this.base = charset.length;
    }

    public String encode(long number) {
        StringBuilder sb = new StringBuilder();
        do {
            sb.insert(0, charset[(int) (number % base)]);
            number /= base; // primitives are passed by value so won't change outer variable
        } while (number > 0);
        return sb.toString();
    }
}
