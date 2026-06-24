# Finance Ledger Microservice

A secure, enterprise-grade Java microservice designed to manage financial purchase transactions and provide real-time currency conversion via integration with the US Treasury Fiscal Data API.

## 📋 Table of Contents
1. [Project Overview](#-project-overview)
2. [Tech Stack](#-tech-stack)
3. [Architectural Highlights](#-architectural-highlights)
4. [How to Run Locally (Plug-and-Play)](#-how-to-run-locally)
5. [Docker Deployment (Optional)](#-docker-deployment)
6. [Testing](#-testing)
7. [API Usage](#-api-usage)

## 🎯 Project Overview
The Finance Ledger Service provides a robust solution for tracking purchase transactions. It ensures *Financial Rigor* by using high-precision data types and provides *Smart Conversion* logic by integrating with external fiscal data. The project is designed for *Ease of Use*, requiring zero external database or server dependencies to get started.

## 🛠️ Tech Stack
* *Language/Framework:* Java 21, Spring Boot 3.4.0
* *Database:* H2 (In-Memory Database) - No installation required
* *Security:* Spring Security, Stateless JWT (JSON Web Token)
* *Integration:* Spring RestClient
* *Testing:* JUnit 5, Mockito (@MockitoBean), Spring Security Test

## 🏛️ Architectural Highlights
* *Zero-Dependency Setup:* Uses an H2 in-memory database and embedded Tomcat server for a truly "Plug-and-Play" experience.
* *Stateless Architecture:* No session state is maintained; authentication via JWT ensures horizontal scalability.
* *Financial Integrity:* Uses BigDecimal with RoundingMode.HALF_UP for all currency calculations to prevent precision loss.
* *Resilience:* Global Exception Handling via @RestControllerAdvice ensures consistent, structured error responses.
* *Fail-Fast Validation:* Jakarta Bean Validation (@Valid) ensures only clean data enters the business logic.

## ⚙️ How to Run Locally
This project is designed for *zero-infrastructure startup*.

1. *Clone the repository.*
2. *Build the Project:*
   ```bash
   mvn clean install
3. *Run the Project:*
   mvn spring-boot:run
