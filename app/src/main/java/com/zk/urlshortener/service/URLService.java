package com.zk.urlshortener.service;

import com.zk.urlshortener.database.URLDatabase;
import com.zk.urlshortener.util.CodeGenerator;

public class URLService {

    private final CodeGenerator generator;
    private final URLDatabase db;

    public URLService(CodeGenerator generator, URLDatabase db) {
        this.generator = generator;
        this.db = db;
    }

    public String shorten(String url) {
        if (url == null || url.isEmpty())
            throw new IllegalArgumentException("URL cannot be empty");

        long id = db.insertOrFind(url);
        String code = generator.encode(id);
        System.out.println("Shortened " + url + " to " + code);
        return code;
    }

    public String resolve(String code) {
        if (code == null || code.isEmpty())
            throw new IllegalArgumentException("Code cannot be empty");

        long id = generator.decode(code);
        String url = db.find(id);

        if (url == null)
            throw new IllegalArgumentException("Short code not found");

        System.out.println("Resolved " + code + " to " + url);
        return url;
    }
}
