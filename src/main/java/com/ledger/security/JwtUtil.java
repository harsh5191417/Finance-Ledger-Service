package com.ledger.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;
import java.security.Key;
import java.util.Date;

/**
 * Utility class for JSON Web Token (JWT) operations.
 * Handles the generation, validation, and claim extraction of JWTs.
 * Uses the {@code io.jsonwebtoken} library for secure token processing.
 */
@Component
public class JwtUtil {

    /**
     * Cryptographically secure key generated for HS256 algorithm.
     */
    private final Key key = Keys.secretKeyFor(SignatureAlgorithm.HS256);

    /**
     * Token validity duration in milliseconds (1 hour).
     */
    private final long validity = 3600000;

    /**
     * Generates a signed JWT for the given username.
     *
     * @param username The subject (user identifier) to encode in the token.
     * @return A signed JWT string.
     */
    public String generateToken(String username) {
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + validity))
                .signWith(key)
                .compact();
    }

    /**
     * Validates the integrity and expiration of a JWT.
     *
     * @param token The JWT string to validate.
     * @return {@code true} if the token is valid and signature matches; {@code false} otherwise.
     */
    public boolean validateToken(String token) {
        try {
            Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token);
            return true;
        } catch (Exception e) {
            // Log exception in a real scenario to identify token rejection reasons
            return false;
        }
    }

    /**
     * Extracts the subject (username) from the JWT.
     *
     * @param token The JWT string.
     * @return The username contained within the token's claims.
     */
    public String getUsername(String token) {
        return Jwts.parserBuilder().setSigningKey(key).build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }
}