package com.codearena.service;

import com.codearena.dto.response.ProblemResponse;
import com.codearena.exception.ResourceNotFoundException;
import com.codearena.model.Problem;
import com.codearena.model.Problem.Difficulty;
import com.codearena.model.StarterCode;
import com.codearena.model.TestCase;
import com.codearena.repository.ProblemRepository;
import com.codearena.repository.StarterCodeRepository;
import com.codearena.repository.TestCaseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * ProblemService handles problem retrieval, filtering, and pagination.
 * Provides problem details with test cases and starter code templates.
 */
@Service
public class ProblemService {
    
    @Autowired
    private ProblemRepository problemRepository;
    
    @Autowired
    private TestCaseRepository testCaseRepository;
    
    @Autowired
    private StarterCodeRepository starterCodeRepository;
    
    /**
     * Get paginated list of active problems with optional filtering.
     * 
     * @param difficulty Optional difficulty filter (EASY, MEDIUM, HARD)
     * @param title Optional title search term
     * @param pageable Pagination parameters
     * @return Page of ProblemResponse objects
     */
    public Page<ProblemResponse> getProblems(String difficulty, String title, Pageable pageable) {
        // Parse difficulty enum or use null for no filter
        Difficulty difficultyEnum = null;
        if (difficulty != null && !difficulty.isEmpty()) {
            try {
                difficultyEnum = Difficulty.valueOf(difficulty.toUpperCase());
            } catch (IllegalArgumentException e) {
                // Invalid difficulty, continue without filter
            }
        }
        
        // Fetch problems from repository
        Page<Problem> problems = problemRepository.findProblems(difficultyEnum, title, pageable);
        
        // Convert to response DTOs
        return problems.map(this::convertToResponse);
    }
    
    /**
     * Get single problem by slug with full details.
     * 
     * @param slug The problem slug identifier
     * @return ProblemResponse with complete problem information
     * @throws ResourceNotFoundException if problem not found
     */
    public ProblemResponse getProblemBySlug(String slug) {
        Problem problem = problemRepository.findBySlug(slug)
                .orElseThrow(() -> new ResourceNotFoundException("Problem not found: " + slug));
        
        return convertToResponse(problem);
    }
    
    /**
     * Get starter code template for a problem in a specific language.
     * 
     * @param slug The problem slug
     * @param language The programming language
     * @return StarterCode template for the given language
     * @throws ResourceNotFoundException if problem or language template not found
     */
    public String getStarterCode(String slug, String language) {
        Problem problem = problemRepository.findBySlug(slug)
                .orElseThrow(() -> new ResourceNotFoundException("Problem not found: " + slug));
        
        // Convert language string to enum
        StarterCode.Language lang = StarterCode.Language.valueOf(language.toUpperCase());
        
        StarterCode starterCode = starterCodeRepository.findByProblemIdAndLanguage(problem.getId(), lang)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Starter code not found for language: " + language));
        
        return starterCode.getCode();
    }
    
    /**
     * Convert Problem entity to ProblemResponse DTO.
     * Includes related test cases, starter codes, and solve status.
     * 
     * @param problem The problem entity
     * @return ProblemResponse with all problem details
     */
    private ProblemResponse convertToResponse(Problem problem) {
        // Get visible test cases only
        List<TestCase> visibleTestCases = testCaseRepository.findByProblemIdAndIsHiddenFalse(problem.getId());
        
        // Get all starter codes for this problem
        List<StarterCode> starterCodes = starterCodeRepository.findByProblemIdAndLanguage(problem.getId(), StarterCode.Language.PYTHON)
                .map(sc -> List.of(sc))
                .orElse(List.of());
        
        // Parse tags from comma-separated string
        List<String> tags = problem.getTags() != null 
                ? Arrays.stream(problem.getTags().split(","))
                    .map(String::trim)
                    .collect(Collectors.toList())
                : List.of();
        
        // Build response
        return ProblemResponse.builder()
                .id(problem.getId())
                .title(problem.getTitle())
                .slug(problem.getSlug())
                .difficulty(problem.getDifficulty().toString())
                .tags(tags)
                .description(problem.getDescription())
                .constraints(problem.getConstraints())
                .examples(problem.getExamples())
                .hints(problem.getHints())
                .isPremium(problem.getIsPremium())
                .acceptanceRate(problem.getAcceptanceRate())
                .isActive(problem.getIsActive())
                .createdAt(problem.getCreatedAt())
                .isSolved(false) // TODO: Check if current user solved
                .isAttempted(false) // TODO: Check if current user attempted
                .build();
    }
}

