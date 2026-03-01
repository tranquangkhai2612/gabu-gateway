# Gabu API Gateway

API Gateway for the Gabu Project – An Email-Based English Training Solution

## Overview

This is a Spring Cloud Gateway implementation that serves as the entry point for all microservices in the Gabu platform. It provides routing, load balancing, circuit breaking, and CORS configuration.

## Features

- **API Routing**: Routes requests to appropriate microservices
- **Circuit Breaker**: Resilience4j circuit breaker for fault tolerance
- **CORS Configuration**: Global CORS support for frontend applications
- **Logging**: Request/Response logging for monitoring
- **Fallback Handling**: Graceful degradation when services are unavailable
- **Health Monitoring**: Actuator endpoints for service health checks

## Technology Stack

- **Spring Boot 4.0.3**
- **Spring Cloud Gateway 2024.0.0**
- **Kotlin 2.2.21**
- **Resilience4j** for circuit breaking
- **Java 21**

## Port Configuration

- **Gateway**: Port 8080

## Service Routes

### User Service (Port 8081)
- `GET/POST/PUT/DELETE /api/users/**` - User management endpoints
- `POST /api/auth/**` - Authentication endpoints

### Course Service (Port 8082)
- `GET/POST/PUT/DELETE /api/courses/**` - Course management endpoints

### Lesson Service (Port 8083)
- `GET/POST/PUT/DELETE /api/lessons/**` - Lesson management endpoints

### Email Service (Port 8084)
- `GET/POST /api/emails/**` - Email service endpoints

### Gateway Endpoints
- `GET /api/gateway/health` - Gateway health check
- `GET /api/gateway/info` - Gateway information and route listing

## Running the Application

### Prerequisites
- Java 21
- Gradle (wrapper included)

### Build
```bash
./gradlew build
```

### Run
```bash
./gradlew bootRun
```

Or run the JAR directly:
```bash
java -jar build/libs/gabu-gateway-0.0.1-SNAPSHOT.jar
```

## Configuration

All configuration is in `src/main/resources/application.yaml`. Key configurations include:

### Service URLs
Update the `uri` properties in the routes section to point to your actual service locations:
```yaml
spring:
  cloud:
    gateway:
      routes:
        - id: user-service
          uri: http://localhost:8081  # Update this
```

### CORS Origins
Update allowed origins for your frontend:
```yaml
spring:
  cloud:
    gateway:
      globalcors:
        corsConfigurations:
          '[/**]':
            allowedOrigins: 
              - "http://localhost:3000"  # Add your frontend URLs
```

### Circuit Breaker Settings
Adjust circuit breaker parameters in the `resilience4j` section based on your needs.

## Monitoring

Access actuator endpoints:
- Health: `http://localhost:8080/actuator/health`
- Gateway routes: `http://localhost:8080/actuator/gateway/routes`
- Circuit breaker status: `http://localhost:8080/actuator/circuitbreakers`

## Fallback Responses

When a service is unavailable, the gateway returns a 503 Service Unavailable response with a JSON error message:
```json
{
  "error": "Service is currently unavailable",
  "message": "Please try again later"
}
```

## Adding New Routes

To add a new service route, update `application.yaml`:

```yaml
spring:
  cloud:
    gateway:
      routes:
        - id: new-service
          uri: http://localhost:8085
          predicates:
            - Path=/api/newservice/**
          filters:
            - StripPrefix=1
            - name: CircuitBreaker
              args:
                name: newServiceCircuitBreaker
                fallbackUri: forward:/fallback/new-service
```

Then add a fallback method in `FallbackController.kt` and circuit breaker configuration.

## Development

### Project Structure
```
src/
├── main/
│   ├── kotlin/
│   │   └── com/khai/gabu_gateway/
│   │       ├── GabuGatewayApplication.kt      # Main application
│   │       ├── config/
│   │       │   └── GatewayConfig.kt            # Gateway configuration
│   │       └── controller/
│   │           ├── FallbackController.kt       # Fallback handlers
│   │           └── HealthController.kt         # Health endpoints
│   └── resources/
│       └── application.yaml                    # Configuration
```

## License

Proprietary - Gabu Project

