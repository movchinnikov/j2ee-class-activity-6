#!/bin/bash

# Build and run the application
echo "Building and running Spring Beans Activity..."
docker compose up --build

# Optional: To run without Docker, you can use:
# mvn clean package && java -jar target/spring-beans-activity-1.0-SNAPSHOT.jar
