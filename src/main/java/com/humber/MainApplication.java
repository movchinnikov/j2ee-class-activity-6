package com.humber;

import com.humber.config.AppConfig;
import com.humber.service.GreetingPrinter;
import com.humber.service.GreetingService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApplication {
    private static final Logger logger = LoggerFactory.getLogger(MainApplication.class);

    public static void main(String[] args) {
        logger.info("Initializing Spring Context...");
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        // --- Use Case 1: Bean Creation Output ---
        logger.info("\n--- Use Case 1: Bean Creation and Basic Usage ---");
        GreetingService service = context.getBean("singletonGreetingService", GreetingService.class);
        logger.info("Retrieved GreetingService bean: {}", service.getGreeting());

        // --- Use Case 2: Dependency Injection Output ---
        logger.info("\n--- Use Case 2: Dependency Injection ---");
        GreetingPrinter printer = context.getBean(GreetingPrinter.class);
        printer.printGreeting();

        // --- Use Case 3: Demostrate Bean Scopes (Singleton vs Prototype) ---
        logger.info("\n--- Use Case 3: Bean Scopes ---");
        
        // Singleton scope
        logger.info("Testing Singleton Scope:");
        GreetingService s1 = context.getBean("singletonGreetingService", GreetingService.class);
        GreetingService s2 = context.getBean("singletonGreetingService", GreetingService.class);
        logger.info("Are both singleton beans the same instance? {}", (s1 == s2));

        // Prototype scope
        logger.info("Testing Prototype Scope:");
        GreetingService p1 = context.getBean("prototypeGreetingService", GreetingService.class);
        GreetingService p2 = context.getBean("prototypeGreetingService", GreetingService.class);
        logger.info("Are both prototype beans the same instance? {}", (p1 == p2));

        // --- Use Case 4: Bean Lifecycle Callbacks ---
        logger.info("\n--- Closing Context (triggers @PreDestroy) ---");
        context.close();
    }
}
