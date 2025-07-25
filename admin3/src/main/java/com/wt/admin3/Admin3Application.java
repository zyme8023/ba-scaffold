package com.wt.admin3;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class Admin3Application {

    public static void main(String[] args) {
        SpringApplication.run(Admin3Application.class, args);
//        Application.launch(JavaFXApp.class,args);
    }

}
