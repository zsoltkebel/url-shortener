package com.zk.urlshortener.database;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public class URLDatabase {

    private final Map<Long, String> store = new ConcurrentHashMap<>();
    private final Map<String, Long> reverseStore = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(100000);

    public long insertOrFind(String url) {
        // Atomic check-and-insert
        return reverseStore.computeIfAbsent(url, u -> {
            long id = nextId.getAndIncrement();
            store.put(id, u);
            return id;
        });
    }

    public String find(long id) {
        return store.get(id);
    }
}