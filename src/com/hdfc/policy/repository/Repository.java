package com.hdfc.policy.repository;
import java.util.*;

public class Repository<T> {
    private Map<String, T> store = new HashMap<>();

    public void add(String id, T obj) {
        store.put(id, obj);
    }

    public T get(String id) {
        return store.get(id);
    }

    public void remove(String id) {
        store.remove(id);
    }

    public Collection<T> listAll() {
        return store.values();
    }

    public boolean contains(String id) {
        return store.containsKey(id);
    }
}



