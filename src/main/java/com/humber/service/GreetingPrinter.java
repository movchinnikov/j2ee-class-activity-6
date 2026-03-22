package com.humber.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
public class GreetingPrinter {
    private static final Logger logger = LoggerFactory.getLogger(GreetingPrinter.class);
    private final GreetingService greetingService;

    // Demonstrating Constructor Injection
    public GreetingPrinter(GreetingService greetingService) {
        this.greetingService = greetingService;
    }

    public void printGreeting() {
        logger.info("GreetingPrinter: Using injected GreetingService - {}", greetingService.getGreeting());
    }
}
