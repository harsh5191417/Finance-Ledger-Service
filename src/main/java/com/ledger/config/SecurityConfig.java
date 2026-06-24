package com.ledger.config;

import com.ledger.security.JwtFilter;
import com.ledger.security.JwtUtil;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

/**
 * Security configuration for the finance ledger service.
 * Defines the security filter chain, stateless session management,
 * and endpoint authorization rules.
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final JwtUtil jwtUtil;

    /**
     * Constructs the SecurityConfig with the required JWT utility.
     * * @param jwtUtil Utility class for handling JWT generation and validation.
     */
    public SecurityConfig(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    /**
     * Configures the {@link SecurityFilterChain} bean.
     * Disables CSRF for stateless REST APIs, enforces stateless session management,
     * and registers the custom JWT filter.
     * * @param http The HttpSecurity object to configure.
     * @return The configured SecurityFilterChain instance.
     * @throws Exception If an error occurs during configuration.
     */
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        return http
                .csrf(csrf -> csrf.disable()) // CSRF disabled for stateless REST API
                .sessionManagement(sess -> sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/auth/login").permitAll()
                        .requestMatchers("/api/purchases/**").permitAll()
                        .anyRequest().authenticated()
                )
                // Register custom JWT filter before standard authentication checks
                .addFilterBefore(new JwtFilter(jwtUtil), UsernamePasswordAuthenticationFilter.class)
                .build();
    }
}