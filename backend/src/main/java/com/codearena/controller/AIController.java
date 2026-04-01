package com.codearena.controller;

import com.codearena.dto.request.AIExplainRequest;
import com.codearena.dto.response.AIExplainResponse;
import com.codearena.service.AIService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

/**
 * AIController handles AI explanation endpoints.
 * Provides AI-powered problem explanations via Claude API.
 */
@RestController
@RequestMapping("/api/ai")
@CrossOrigin(origins = {"http://localhost:5173", "http://localhost:3000"})
public class AIController {
    
    @Autowired
    private AIService aiService;
    
    /**
     * Generate AI explanation for a problem.
     * Requires PAID subscription.
     * 
     * POST /api/ai/explain
     * 
     * @param request AIExplainRequest with problem slug
     * @return AIExplainResponse with Claude's explanation
     */
    @PostMapping("/explain")
    public ResponseEntity<AIExplainResponse> explainProblem(@Valid @RequestBody AIExplainRequest request) {
        // Get current user
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        
        // Generate explanation
        AIExplainResponse response = aiService.explainProblem(request.getProblemSlug(), username);
        return ResponseEntity.ok(response);
    }
}

