package com.hdfc.policy.repository;

import java.util.*;

public class Repository<T> {
    private Map<String, T> storage = new HashMap<>();

    public void add(String id, T obj) {
        storage.put(id, obj);
    }

    public T get(String id) {
        return storage.get(id);
    }

    public void remove(String id) {
        storage.remove(id);
    }

    public Collection<T> listAll() {
        return storage.values();
    }
}
