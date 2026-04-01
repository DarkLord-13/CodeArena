package com.codearena.controller;

import com.codearena.dto.response.UserProfileResponse;
import com.codearena.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

/**
 * UserController handles user profile endpoints.
 * Provides access to user information and statistics.
 */
@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = {"http://localhost:5173", "http://localhost:3000"})
public class UserController {
    
    @Autowired
    private UserService userService;
    
    /**
     * Get public user profile by username.
     * 
     * GET /api/users/profile/:username
     * 
     * @param username Username to retrieve profile for
     * @return User profile with statistics
     */
    @GetMapping("/profile/{username}")
    public ResponseEntity<UserProfileResponse> getUserProfile(@PathVariable String username) {
        UserProfileResponse profile = userService.getUserProfile(username);
        return ResponseEntity.ok(profile);
    }
    
    /**
     * Get current authenticated user's profile.
     * 
     * GET /api/users/me
     * 
     * @return Current user's profile information
     */
    @GetMapping("/me")
    public ResponseEntity<UserProfileResponse> getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        
        UserProfileResponse profile = userService.getUserProfile(username);
        return ResponseEntity.ok(profile);
    }
}

