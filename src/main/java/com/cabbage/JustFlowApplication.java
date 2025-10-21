package com.cabbage;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
public class JustFlowApplication {
    public static void main(String[] args) {
        SpringApplication application = new SpringApplication(JustFlowApplication.class);
        application.run(args);
    }
}