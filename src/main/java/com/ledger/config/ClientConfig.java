package com.ledger.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

/**
 * Configuration class for defining infrastructure beans.
 * This class centralizes the initialization of external service clients,
 * ensuring they are managed by the Spring IoC container for easy injection
 * and modular testing.
 */
@Configuration
public class ClientConfig {

    /**
     * Creates and configures a {@link RestClient.Builder} bean.
     * Providing the builder as a bean allows other components to inject
     * and configure their own specific client instances (e.g., base URLs,
     * interceptors) while maintaining a clean architecture.
     *
     * @return A new instance of {@link RestClient.Builder}.
     */
    @Bean
    public RestClient.Builder restClientBuilder() {
        return RestClient.builder();
    }
}