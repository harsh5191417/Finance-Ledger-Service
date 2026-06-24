package com.ledger.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

/**
 * Filter responsible for intercepting incoming HTTP requests to validate JWT tokens.
 * As a stateless filter, it extracts the Bearer token, validates it against the
 * {@link JwtUtil}, and populates the SecurityContext if the token is valid.
 */
public class JwtFilter extends OncePerRequestFilter {

    private final JwtUtil jwtUtil;

    /**
     * Constructs the filter with the required JWT utility.
     *
     * @param jwtUtil The utility class used to validate tokens and extract subject information.
     */
    public JwtFilter(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    /**
     * Intercepts each request, checks for an Authorization header, validates the token,
     * and sets the authentication context for the remainder of the filter chain.
     *
     * @param request     The incoming HTTP request.
     * @param response    The HTTP response.
     * @param filterChain The filter chain to continue execution.
     * @throws ServletException If a servlet error occurs.
     * @throws IOException      If an I/O error occurs.
     */
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        String authHeader = request.getHeader("Authorization");

        // Validate that the header exists and uses the Bearer schema
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            String token = authHeader.substring(7);

            if (jwtUtil.validateToken(token)) {
                // Assign a default ROLE_USER to ensure authorization passes Spring Security checks
                List<SimpleGrantedAuthority> authorities = Collections.singletonList(new SimpleGrantedAuthority("ROLE_USER"));

                // Populate the SecurityContext with the authenticated user and their authorities
                SecurityContextHolder.getContext().setAuthentication(
                        new UsernamePasswordAuthenticationToken(jwtUtil.getUsername(token), null, authorities));
            }
        }

        // Pass the request forward to the next filter in the chain
        filterChain.doFilter(request, response);
    }
}