package com.codearena.service;

import com.codearena.dto.response.UserProfileResponse;
import com.codearena.exception.ResourceNotFoundException;
import com.codearena.model.User;
import com.codearena.repository.ProblemSolvedRepository;
import com.codearena.repository.SubmissionRepository;
import com.codearena.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * UserService handles user profile retrieval and user-related operations.
 * Provides statistics about solved problems and submission history.
 */
@Service
public class UserService {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private ProblemSolvedRepository problemSolvedRepository;
    
    @Autowired
    private SubmissionRepository submissionRepository;
    
    /**
     * Get user profile information including statistics.
     * 
     * @param username The username to retrieve profile for
     * @return UserProfileResponse with user details and stats
     * @throws ResourceNotFoundException if user not found
     */
    public UserProfileResponse getUserProfile(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + username));
        
        // Get count of solved problems by difficulty
        int totalSolved = problemSolvedRepository.countSolvedByUser(user.getId());
        int easySolved = problemSolvedRepository.countEasySolvedByUser(user.getId());
        int mediumSolved = problemSolvedRepository.countMediumSolvedByUser(user.getId());
        int hardSolved = problemSolvedRepository.countHardSolvedByUser(user.getId());
        
        // Build and return profile response
        return UserProfileResponse.builder()
                .id(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .role(user.getRole().toString())
                .subscription(user.getSubscription().toString())
                .createdAt(user.getCreatedAt())
                .totalSolved(totalSolved)
                .easySolved(easySolved)
                .mediumSolved(mediumSolved)
                .hardSolved(hardSolved)
                .totalSubmissions(0) // Placeholder for now
                .acceptanceRate(0.0) // Placeholder for now
                .build();
    }
    
    /**
     * Get current authenticated user by username.
     * 
     * @param username The username to retrieve
     * @return User entity
     * @throws ResourceNotFoundException if user not found
     */
    public User getUserByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + username));
    }
}

