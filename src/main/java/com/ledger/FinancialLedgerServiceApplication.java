package com.ledger;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main entry point for the Finance Ledger Microservice.
 * This class bootstraps the Spring Boot application context, enabling auto-configuration,
 * component scanning, and property source loading.
 */
@SpringBootApplication
public class FinancialLedgerServiceApplication {

    /**
     * Main method that launches the application.
     *
     * @param args Command-line arguments passed at startup.
     */
    public static void main(String[] args) {
        SpringApplication.run(FinancialLedgerServiceApplication.class, args);
    }
}