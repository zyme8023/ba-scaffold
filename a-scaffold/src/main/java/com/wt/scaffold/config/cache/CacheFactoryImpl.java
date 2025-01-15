package com.wt.scaffold.config.cache;

import java.util.HashMap;
import java.util.Map;

public class CacheFactoryImpl implements CacheFactory{

    Map<String, Cache<?,?>> map = new HashMap<>();

    @Override
    public <K,V> Cache createCache(String name) {
        return map.computeIfAbsent(name,k -> new Cache());
    }

    @Override
    public void removeCache(String name) {
        map.remove(name);
    }

}
