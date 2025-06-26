package com.wt.admin3.config.cache;

public interface CacheFactory {


    <K,V> Cache createCache(String name);

    void removeCache(String name);

}
