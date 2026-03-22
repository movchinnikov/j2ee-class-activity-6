package com.humber.service;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class GreetingService {
    private static final Logger logger = LoggerFactory.getLogger(GreetingService.class);
    private final String message;

    public GreetingService() {
        this.message = "Hello, Spring Beans!";
    }

    public String getGreeting() {
        return message;
    }

    @PostConstruct
    public void init() {
        logger.info("GreetingService Bean: PostConstruct - Bean is initialized.");
    }

    @PreDestroy
    public void cleanup() {
        logger.info("GreetingService Bean: PreDestroy - Bean is about to be destroyed.");
    }
}
