package com.codearena.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;

/**
 * JwtService handles JWT token generation, validation, and claims extraction.
 * Uses HS256 algorithm with configurable expiration times.
 */
@Service
public class JwtService {
    
    @Value("${jwt.secret}")
    private String jwtSecret;
    
    @Value("${jwt.expiration}")
    private long jwtExpiration;
    
    @Value("${jwt.refresh-expiration}")
    private long refreshTokenExpiration;
    
    /**
     * Generate an access token for the given username.
     * Access tokens expire after jwt.expiration milliseconds.
     * 
     * @param username The username to encode in the token
     * @return Signed JWT access token
     */
    public String generateAccessToken(String username) {
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + jwtExpiration))
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                .compact();
    }
    
    /**
     * Generate a refresh token for the given username.
     * Refresh tokens have longer expiration for token renewal.
     * 
     * @param username The username to encode in the token
     * @return Signed JWT refresh token
     */
    public String generateRefreshToken(String username) {
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + refreshTokenExpiration))
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                .compact();
    }
    
    /**
     * Validate a JWT token.
     * 
     * @param token The token to validate
     * @return true if token is valid and not expired
     */
    public boolean isTokenValid(String token) {
        try {
            Jwts.parser()
                    .verifyWith(getSigningKey())
                    .build()
                    .parseSignedClaims(token);
            return true;
        } catch (Exception e) {
            // Token is invalid or expired
            return false;
        }
    }
    
    /**
     * Extract username from a valid JWT token.
     * 
     * @param token The JWT token
     * @return The username encoded in the token
     */
    public String extractUsername(String token) {
        return getClaims(token).getSubject();
    }
    
    /**
     * Extract all claims from a valid JWT token.
     * 
     * @param token The JWT token
     * @return Claims object containing token data
     */
    private Claims getClaims(String token) {
        return Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
    
    /**
     * Get the signing key for JWT operations.
     * 
     * @return SecretKey derived from jwt.secret property
     */
    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(jwtSecret.getBytes());
    }
    
    /**
     * Get access token expiration time in milliseconds.
     * 
     * @return Expiration duration
     */
    public long getExpirationTime() {
        return jwtExpiration;
    }
}

