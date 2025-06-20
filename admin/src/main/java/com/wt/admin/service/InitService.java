package com.wt.admin.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;

@Slf4j
public class InitService {

    @EventListener
    public void init(ApplicationReadyEvent event) {
        log.debug("Init Service Start");
        log.debug("Init Service End");
    }

}
