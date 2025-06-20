package com.wt.admin.config.cache;

public interface CacheFactory {


    <K,V> Cache createCache(String name);

    void removeCache(String name);

}
