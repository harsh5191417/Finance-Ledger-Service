# Finance Ledger Service - System Architecture

## 1. Project Overview: The "Why"
The Finance Ledger Service is an enterprise-grade microservice designed to solve the challenge of cross-currency financial transaction management. 

In a global business environment, transactions are typically recorded in a base currency (USD), but stakeholders often require real-time visibility of these transactions in local currencies based on historical market performance. This service provides:
* *Transaction Lifecycle Management:* Secure creation and retrieval of purchase records.
* *Financial Precision:* Guaranteed accuracy in currency conversion using high-precision math.
* *Automated Reconciliation:* On-the-fly integration with the US Treasury Fiscal Data API to fetch historical exchange rates, ensuring reporting is always based on the correct date of the transaction.
* *Ease of Use:* A "Plug-and-Play" design that requires zero external infrastructure, making it instantly portable for development and demonstration purposes.

---

## 2. Technical Architecture: The "All-in-One" Breakdown

### A. Zero-Dependency Strategy ("Plug-and-Play")
To ensure the project is instantly usable for developers:
* *Embedded Database:* Utilizes *H2 In-Memory Database*. It requires no external installation or configuration. The schema is automatically generated on startup, ensuring a seamless "run-and-test" experience.
* *Embedded Server:* Runs on Spring Boot's embedded Tomcat server, eliminating the need for external application server installations.

### B. Core Architecture & Layering
The application adheres to a strict *Layered Architecture* to ensure modularity, maintainability, and testability:
* *Presentation Layer (controller):* Handles HTTP mapping. It utilizes jakarta.validation for "fail-fast" input validation and ResponseEntity to provide standardized API responses.
* *Service Layer (service):* The orchestration hub. It contains business logic and transaction boundaries using @Transactional.
* *Integration Layer (client):* Uses Spring RestClient to abstract communication with the US Treasury API, enabling clean, decoupled service integration.
* *Persistence Layer (repository & entity):* Implements Spring Data JPA. Entities use BigDecimal with specified precision to handle financial data accurately.

### C. Security Implementation
The service employs a *Stateless Security Model*:
* *JWT Authentication:* Authentication is handled entirely via JSON Web Tokens. Because no session state is maintained on the server, the service is horizontally scalable.
* *Custom Security Filter:* The JwtFilter implements OncePerRequestFilter, intercepting all incoming traffic to validate tokens and populate the SecurityContextHolder before the request reaches the business logic.
* *Cryptographic Rigor:* Keys are generated using io.jsonwebtoken with HS256 signatures, ensuring secure, random secret management.

### D. Resilience & Financial Precision
* *Global Exception Handling:* A @RestControllerAdvice class intercepts all application exceptions, preventing internal stack traces from leaking and ensuring clients always receive a consistent, structured JSON error response.
* *Math Accuracy:* All currency calculations use BigDecimal combined with RoundingMode.HALF_UP. This avoids the inherent floating-point errors of Double or Float types, which is essential for financial reporting.

### E. Testing Strategy
* *Unit Testing:* The service layer is tested using MockitoExtension. Mocks isolate the business logic, while AssertJ provides expressive assertions for financial calculations.
* *Integration Testing:* The web layer is validated using @WebMvcTest. This allows us to test security configurations and request mappings in isolation, ensuring the API behaves correctly without needing a full application startup.

### F. Infrastructure & Containerization
* *Docker-Ready:* While designed for "Plug-and-Play" local use, the application is packaged via a *multi-stage Docker build*. This allows for seamless migration to cloud environments (Kubernetes/ECS) when external databases are introduced.
* *Environment Configuration:* Sensitive configurations are externalized through Spring properties, making the service fully portable.

### G. Scalability Roadmap
* *Caching:* Future implementation of Redis to cache historical exchange rates.
* *Observability:* Integration of Spring Boot Actuator with Prometheus/Grafana.
* *API Gateway:* Transitioning JWT validation to an upstream API Gateway.
