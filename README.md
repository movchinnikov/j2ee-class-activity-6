# Spring Beans Lifecycle and Scopes Activity

This project demonstrates the basics of Spring Beans, their lifecycle callbacks, dependency injection, and different bean scopes (Singleton vs. Prototype).

## Features
- **Bean Definition**: Uses `@Configuration` and `@Bean` for explicit bean definition.
- **Dependency Injection**: Demonstrates constructor injection using `@Autowired`.
- **Lifecycle Callbacks**: Uses `@PostConstruct` and `@PreDestroy` for bean initialization and destruction logging.
- **Bean Scopes**: Compares `singleton` and `prototype` scopes.
- **Dockerized**: Includes `Dockerfile` and `docker-compose.yml` for easy execution.

## Requirements
- Docker and Docker Compose
- OR Java 17+ and Maven 3.9+ (if running locally)

## How to Run

### Using Docker (Simplified)
Run the provided script:
```bash
./run.sh
```

Or manually:
```bash
docker compose up --build
```

### Running Locally
```bash
mvn clean package
java -jar target/spring-beans-activity-1.0-SNAPSHOT.jar
```

## Project Structure
- `src/main/java/com/humber/service/GreetingService.java`: The core service with lifecycle callbacks.
- `src/main/java/com/humber/service/GreetingPrinter.java`: Demonstrates dependency injection.
- `src/main/java/com/humber/config/AppConfig.java`: Spring configuration class.
- `src/main/java/com/humber/MainApplication.java`: Main entry point to demonstrate all use cases.
