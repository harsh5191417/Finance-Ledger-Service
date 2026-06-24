# Finance Ledger Microservice

A secure, enterprise-grade Java microservice designed to manage financial purchase transactions and provide real-time currency conversion via integration with the US Treasury Fiscal Data API.

## 📋 Table of Contents
1. [Tech Stack](#-tech-stack)
2. [Architectural Highlights](#-architectural-highlights)
3. [Prerequisites](#-prerequisites)
4. [How to Run Locally](#-how-to-run-locally)
5. [Docker Deployment](#-docker-deployment)
6. [Testing](#-testing)
7. [API Usage](#-api-usage)

## 🛠 Tech Stack
* **Language/Framework:** Java 21, Spring Boot 3.4.0
* **Security:** Spring Security, Stateless JWT (JSON Web Token)
* **Persistence:** PostgreSQL, Spring Data JPA
* **Integration:** Spring `RestClient`
* **Containerization:** Docker, Docker Compose
* **Testing:** JUnit 5, Mockito (`@MockitoBean`), Spring Security Test

## 🏛 Architectural Highlights
* **Stateless Architecture:** No session state is maintained; authentication is handled via JWT, enabling horizontal scalability.
* **Layered Design:** Strict separation between Controller, Service, and Repository layers to ensure modularity.
* **Financial Integrity:** Uses `BigDecimal` with `RoundingMode.HALF_UP` for all currency calculations to prevent precision loss.
* **Fail-Fast Validation:** Jakarta Bean Validation (`@Valid`) implemented at the controller level to prevent processing malformed requests.
* **Resilience:** Global Exception Handling via `@RestControllerAdvice` ensures consistent, structured error responses for API consumers.

##   Prerequisites
* **JDK:** Java 21 installed.
* **Build Tool:** Apache Maven 3.9+.
* **Database:** PostgreSQL.
* **Tooling:** Docker Desktop (if using containerized deployment).

## ⚙️ How to Run Locally
1. **Clone the repository.**
2. **Configure Database:** Update `src/main/resources/application.properties` with your PostgreSQL credentials:
   ```properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/your_db_name
   spring.datasource.username=your_username
   spring.datasource.password=your_password