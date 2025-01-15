package com.wt.scaffold.config.cache;

public interface CacheFactory {


    <K,V> Cache createCache(String name);

    void removeCache(String name);

}
