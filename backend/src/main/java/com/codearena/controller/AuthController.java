package com.codearena.controller;

import com.codearena.dto.request.LoginRequest;
import com.codearena.dto.request.SignupRequest;
import com.codearena.dto.response.AuthResponse;
import com.codearena.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * AuthController handles user authentication endpoints.
 * Provides signup, login, and token refresh functionality.
 */
@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = {"http://localhost:5173", "http://localhost:3000"})
public class AuthController {
    
    @Autowired
    private AuthService authService;
    
    /**
     * Register a new user account.
     * 
     * POST /api/auth/signup
     * 
     * @param request SignupRequest with username, email, password
     * @return AuthResponse with JWT tokens on success
     */
    @PostMapping("/signup")
    public ResponseEntity<AuthResponse> signup(@Valid @RequestBody SignupRequest request) {
        AuthResponse response = authService.signup(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
    
    /**
     * Authenticate user and generate JWT tokens.
     * 
     * POST /api/auth/login
     * 
     * @param request LoginRequest with email/username and password
     * @return AuthResponse with JWT tokens on success
     */
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        AuthResponse response = authService.login(request);
        return ResponseEntity.ok(response);
    }
    
    /**
     * Refresh access token using refresh token.
     * 
     * POST /api/auth/refresh
     * 
     * @param request Object with refreshToken field
     * @return AuthResponse with new access token
     */
    @PostMapping("/refresh")
    public ResponseEntity<AuthResponse> refreshToken(@RequestBody java.util.Map<String, String> request) {
        String refreshToken = request.get("refreshToken");
        AuthResponse response = authService.refreshToken(refreshToken);
        return ResponseEntity.ok(response);
    }
    
    /**
     * Logout user (invalidate tokens on client side).
     * 
     * POST /api/auth/logout
     * 
     * @return Success message
     */
    @PostMapping("/logout")
    public ResponseEntity<java.util.Map<String, String>> logout() {
        return ResponseEntity.ok(java.util.Map.of("message", "Successfully logged out"));
    }
}

