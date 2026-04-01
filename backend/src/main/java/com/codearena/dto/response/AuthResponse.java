package com.codearena.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * AuthResponse DTO for authentication endpoint responses.
 * Returns user information, access token, and refresh token.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthResponse {
    
    private Long userId;
    private String username;
    private String email;
    private String role;
    private String subscription;
    private String accessToken;
    private String refreshToken;
    private Long expiresIn; // milliseconds
}

