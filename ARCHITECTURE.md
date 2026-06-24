# Finance Ledger Service - Project Documentation

## 1. Project Overview: The "Why"
The Finance Ledger Service is an enterprise-grade microservice designed to solve the challenge of cross-currency financial transaction management.

In a global business environment, transactions are typically recorded in a base currency (USD), but stakeholders often require real-time visibility of these transactions in local currencies based on historical market performance. This service provides:
* **Transaction Lifecycle Management:** Secure creation and retrieval of purchase records.
* **Financial Precision:** Guaranteed accuracy in currency conversion using high-precision math.
* **Automated Reconciliation:** On-the-fly integration with the US Treasury Fiscal Data API to fetch historical exchange rates, ensuring reporting is always based on the correct date of the transaction.
* **Production-Ready Foundation:** A stateless, containerized, and secure design that is ready for horizontal scaling in cloud environments.

---

## 2. Technical Architecture: The "All-in-One" Breakdown

### A. Core Architecture & Layering
The application adheres to a strict **Layered Architecture** to ensure modularity, maintainability, and testability:
* **Presentation Layer (`controller`):** Handles HTTP mapping. It utilizes `jakarta.validation` for "fail-fast" input validation and `ResponseEntity` to provide standardized API responses.
* **Service Layer (`service`):** The orchestration hub. It contains business logic and transaction boundaries using `@Transactional`.
* **Integration Layer (`client`):** Uses Spring `RestClient` to abstract communication with the US Treasury API, enabling clean, decoupled service integration.
* **Persistence Layer (`repository` & `entity`):** Implements Spring Data JPA. Entities use `BigDecimal` with specified precision to handle financial data without rounding errors.

### B. Security Implementation
The service employs a **Stateless Security Model**:
* **JWT Authentication:** Authentication is handled entirely via JSON Web Tokens. Because no session state is maintained on the server, the service is horizontally scalable.
* **Custom Security Filter:** The `JwtFilter` implements `OncePerRequestFilter`, intercepting all incoming traffic to validate tokens and populate the `SecurityContextHolder` before the request reaches the business logic.
* **Cryptographic Rigor:** Keys are generated using `io.jsonwebtoken` with `HS256` signatures, ensuring secure, random secret management.

### C. Resilience & Financial Precision
* **Global Exception Handling:** A `@RestControllerAdvice` class intercepts all application exceptions, preventing internal stack traces from leaking and ensuring clients always receive a consistent, structured JSON error response.
* **Math Accuracy:** All currency calculations use `BigDecimal` combined with `RoundingMode.HALF_UP`. This avoids the inherent floating-point errors of `Double` or `Float` types, which is essential for financial reporting.

### D. Testing Strategy
* **Unit Testing:** The service layer is tested using `MockitoExtension`. Mocks isolate the business logic, while `AssertJ` provides expressive assertions for financial calculations.
* **Integration Testing:** The web layer is validated using `@WebMvcTest`. This allows us to test security configurations and request mappings in isolation, ensuring the API behaves correctly without needing a full application startup.

### E. Infrastructure & Containerization
* **Docker-First Design:** The application follows the **12-Factor App methodology**. It is packaged via a **multi-stage Docker build**, ensuring a minimal, production-ready runtime footprint.
* **Environment Configuration:** All sensitive configurations are externalized through Spring properties/environment variables, making the service portable across local, CI/CD, and production environments.
* **Orchestration:** The service is designed to be easily deployed via Docker Compose or Kubernetes, supporting rolling updates and high availability.

### F. Scalability Roadmap
* **Caching:** Future implementation of Redis to cache historical exchange rates, reducing external API latency.
* **Observability:** Integration of Spring Boot Actuator with Prometheus/Grafana for real-time monitoring.
* **API Gateway:** Transitioning JWT validation and rate-limiting to an upstream API Gateway to simplify microservice architecture further.