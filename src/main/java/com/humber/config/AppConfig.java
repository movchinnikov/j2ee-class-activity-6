package com.humber.config;

import com.humber.service.GreetingPrinter;
import com.humber.service.GreetingService;
import org.springframework.context.annotation.Bean;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
public class AppConfig {

    @Bean
    @Scope("singleton")
    public GreetingService singletonGreetingService() {
        return new GreetingService();
    }

    @Bean
    @Scope("prototype")
    public GreetingService prototypeGreetingService() {
        return new GreetingService();
    }

    @Bean
    public GreetingPrinter greetingPrinter(@Qualifier("singletonGreetingService") GreetingService service) {
        return new GreetingPrinter(service);
    }
}
