package com.wt.scaffold.service;

import jakarta.annotation.Resource;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.stereotype.Service;

import java.util.concurrent.Executor;

@Service
public class InitService implements ApplicationListener<ApplicationReadyEvent> {

    @Resource
    private Executor publicThread;
    @Override
    public void onApplicationEvent(ApplicationReadyEvent event) {

    }
}
