package com.codearena.controller;

import com.codearena.dto.response.ProblemResponse;
import com.codearena.service.ProblemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * ProblemController handles problem retrieval and detail endpoints.
 * Provides access to problem lists, details, and starter code templates.
 */
@RestController
@RequestMapping("/api/problems")
@CrossOrigin(origins = {"http://localhost:5173", "http://localhost:3000"})
public class ProblemController {
    
    @Autowired
    private ProblemService problemService;
    
    /**
     * Get paginated list of problems with optional filtering.
     * 
     * GET /api/problems?page=0&size=20&difficulty=EASY&search=sum
     * 
     * @param page Page number (0-indexed)
     * @param size Number of problems per page
     * @param difficulty Optional difficulty filter (EASY, MEDIUM, HARD)
     * @param search Optional title search term
     * @return Paginated list of problems
     */
    @GetMapping
    public ResponseEntity<Page<ProblemResponse>> getProblems(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(required = false) String difficulty,
            @RequestParam(required = false) String search) {
        
        Pageable pageable = PageRequest.of(page, size);
        Page<ProblemResponse> problems = problemService.getProblems(difficulty, search, pageable);
        return ResponseEntity.ok(problems);
    }
    
    /**
     * Get full problem details by slug.
     * 
     * GET /api/problems/:slug
     * 
     * @param slug Problem identifier
     * @return Problem details with test cases and starter code
     */
    @GetMapping("/{slug}")
    public ResponseEntity<ProblemResponse> getProblemBySlug(@PathVariable String slug) {
        ProblemResponse problem = problemService.getProblemBySlug(slug);
        return ResponseEntity.ok(problem);
    }
    
    /**
     * Get starter code template for a problem.
     * 
     * GET /api/problems/:slug/starter-code?language=PYTHON
     * 
     * @param slug Problem identifier
     * @param language Programming language (PYTHON, JAVASCRIPT, CPP, JAVA)
     * @return Starter code template
     */
    @GetMapping("/{slug}/starter-code")
    public ResponseEntity<java.util.Map<String, String>> getStarterCode(
            @PathVariable String slug,
            @RequestParam String language) {
        
        String code = problemService.getStarterCode(slug, language);
        return ResponseEntity.ok(java.util.Map.of("code", code));
    }
}

