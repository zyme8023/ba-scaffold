package com.wt.admin3.config.cache;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class Cache<K,V> {

    private final Map<K,V> map = new ConcurrentHashMap<>(10);

    public void put(K key, V value) {
        map.put(key, value);
    }

    public V get(K key) {
        return map.get(key);
    }

    public List<V> getValues() {
        return map.values().stream().toList();
    }

}
