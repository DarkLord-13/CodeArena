package com.codearena.service;

import com.codearena.dto.request.LoginRequest;
import com.codearena.dto.request.SignupRequest;
import com.codearena.dto.response.AuthResponse;
import com.codearena.exception.ResourceNotFoundException;
import com.codearena.exception.UnauthorizedException;
import com.codearena.model.User;
import com.codearena.repository.UserRepository;
import com.codearena.security.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

/**
 * AuthService handles user authentication, registration, and token management.
 * Manages JWT token generation and user credential validation.
 */
@Service
public class AuthService {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private JwtService jwtService;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    /**
     * Register a new user with email, username, and password.
     * Validates that username and email are unique.
     * 
     * @param request SignupRequest containing user registration details
     * @return AuthResponse with user info and JWT tokens
     * @throws UnauthorizedException if username or email already exists
     */
    public AuthResponse signup(SignupRequest request) {
        // Validate passwords match
        if (!request.getPassword().equals(request.getConfirmPassword())) {
            throw new IllegalArgumentException("Passwords do not match");
        }
        
        // Check if username already exists
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new UnauthorizedException("Username already exists");
        }
        
        // Check if email already exists
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new UnauthorizedException("Email already exists");
        }
        
        // Create new user entity
        User user = User.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .build();
        
        // Save user to database
        user = userRepository.save(user);
        
        // Generate JWT tokens
        String accessToken = jwtService.generateAccessToken(user.getUsername());
        String refreshToken = jwtService.generateRefreshToken(user.getUsername());
        
        // Return authentication response
        return AuthResponse.builder()
                .userId(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .role(user.getRole().toString())
                .subscription(user.getSubscription().toString())
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .expiresIn(jwtService.getExpirationTime())
                .build();
    }
    
    /**
     * Authenticate user with email/username and password.
     * Validates credentials and returns JWT tokens on success.
     * 
     * @param request LoginRequest with email/username and password
     * @return AuthResponse with user info and JWT tokens
     * @throws UnauthorizedException if credentials are invalid
     */
    public AuthResponse login(LoginRequest request) {
        // Find user by username or email
        User user = userRepository.findByUsername(request.getEmailOrUsername())
                .orElseGet(() -> {
                    return userRepository.findByEmail(request.getEmailOrUsername())
                            .orElseThrow(() -> new UnauthorizedException("Invalid credentials"));
                });
        
        // Validate password
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new UnauthorizedException("Invalid credentials");
        }
        
        // Generate JWT tokens
        String accessToken = jwtService.generateAccessToken(user.getUsername());
        String refreshToken = jwtService.generateRefreshToken(user.getUsername());
        
        // Return authentication response
        return AuthResponse.builder()
                .userId(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .role(user.getRole().toString())
                .subscription(user.getSubscription().toString())
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .expiresIn(jwtService.getExpirationTime())
                .build();
    }
    
    /**
     * Refresh an expired access token using a valid refresh token.
     * Generates a new access token if refresh token is valid.
     * 
     * @param refreshToken The refresh token
     * @return AuthResponse with new access token
     * @throws UnauthorizedException if refresh token is invalid or expired
     */
    public AuthResponse refreshToken(String refreshToken) {
        // Validate refresh token
        if (!jwtService.isTokenValid(refreshToken)) {
            throw new UnauthorizedException("Invalid or expired refresh token");
        }
        
        // Extract username from refresh token
        String username = jwtService.extractUsername(refreshToken);
        
        // Find user in database
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        
        // Generate new access token
        String newAccessToken = jwtService.generateAccessToken(username);
        
        // Return response with new access token
        return AuthResponse.builder()
                .userId(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .role(user.getRole().toString())
                .subscription(user.getSubscription().toString())
                .accessToken(newAccessToken)
                .refreshToken(refreshToken)
                .expiresIn(jwtService.getExpirationTime())
                .build();
    }
}

