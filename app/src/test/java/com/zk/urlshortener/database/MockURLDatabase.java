package com.zk.urlshortener.database;

import java.util.HashMap;
import java.util.Map;

public class MockURLDatabase extends URLDatabase {

    private final Map<Long, String> store = new HashMap<>();
    private long nextId = 1;

    public MockURLDatabase() {
        super(null);
    }
    
    @Override
    public long insertOrFind(String url) {
        for (Map.Entry<Long, String> e : store.entrySet()) {
            if (e.getValue().equals(url))
                return e.getKey();
        }
        long id = nextId++;
        store.put(id, url);
        return id;
    }

    @Override
    public String find(long id) {
        return store.get(id);
    }
}
