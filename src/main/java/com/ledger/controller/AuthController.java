package com.ledger.controller;

import com.ledger.security.JwtUtil;
import org.springframework.web.bind.annotation.*;

/**
 * Controller responsible for authentication operations.
 * Exposes endpoints for users to acquire security tokens required
 * for accessing protected resources within the finance ledger service.
 */
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final JwtUtil jwtUtil;

    /**
     * Constructs the controller with the necessary JWT utility for token generation.
     *
     * @param jwtUtil The utility class used to sign and create JWT tokens.
     */
    public AuthController(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    /**
     * Authenticates a user and issues a JSON Web Token (JWT).
     * <p>
     * Note: In a production environment, this method should validate
     * user credentials against a database or identity provider before
     * issuing a token.
     * </p>
     *
     * @param username The identifier for the user requesting access.
     * @return A signed JWT string acting as a bearer token for future requests.
     */
    @PostMapping("/login")
    public String login(@RequestParam String username) {
        return jwtUtil.generateToken(username);
    }
}