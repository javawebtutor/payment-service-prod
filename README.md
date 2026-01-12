# payment-service (Java 21, Spring Boot)

Downstream payment REST API with:
- Strict header validation using interceptor + Validator (no @RequestHeader, no Bean Validation)
- Service-layer request validation (multiple errors, no fail-fast)
- Standard error contract (never leaks Spring default errors)
- MDC requestId + JSON structured logging (logstash encoder)
- Thin controllers, HTTP-agnostic services

## Requirements
- Java 21
- Maven 3.9+

## Run
```bash
mvn clean spring-boot:run
