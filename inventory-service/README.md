# Spring Boot Java 17 Starter

A minimal Maven-based Spring Boot project configured with:
- Spring Boot parent: `3.3.3`
- Java: `17`
- Spring Web
- Spring Boot Test

## Requirements
- JDK 17
- Maven 3.6.3 or later (or use the Maven wrapper from your IDE)

## Run the application

From the project root, run:

```bash
mvn clean spring-boot:run
```

Or run `InventoryServiceApplication` from your IDE.

## Test the endpoint

Open:

`http://localhost:8080/api/hello`

Expected response:

`Hello! Spring Boot 3.3.3 is running with Java 17.`

## Run tests

```bash
mvn test
```
