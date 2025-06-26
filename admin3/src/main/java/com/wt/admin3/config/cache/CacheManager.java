package com.wt.admin3.config.cache;

import com.fasterxml.jackson.databind.ObjectMapper;

public class CacheManager {

    final ObjectMapper json = new ObjectMapper();
    private static CacheFactoryImpl cacheFactory = new CacheFactoryImpl();

    public static Cache getCache(String name){
        return cacheFactory.createCache(name);
    }



}
