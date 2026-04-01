package com.codearena.service;

import com.codearena.dto.response.SubmissionResponse;
import com.codearena.model.Problem;
import com.codearena.model.Submission;
import com.codearena.model.Submission.Verdict;
import com.codearena.model.User;
import com.codearena.repository.ProblemRepository;
import com.codearena.repository.SubmissionRepository;
import com.codearena.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

/**
 * SubmissionService manages code submission storage and retrieval.
 * Tracks submission history and user progress on problems.
 */
@Service
public class SubmissionService {
    
    @Autowired
    private SubmissionRepository submissionRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private ProblemRepository problemRepository;
    
    /**
     * Save a code submission to the database.
     * 
     * @param username Username of the submitter
     * @param problemSlug Problem identifier
     * @param language Programming language
     * @param code User-submitted code
     * @param verdict Judgment result (ACCEPTED, WRONG_ANSWER, etc.)
     * @param runtime Execution time in milliseconds
     * @param passedTestCases Number of passing test cases
     * @param totalTestCases Total number of test cases
     * @param errorMessage Any error message from execution
     * @return SubmissionResponse with submission details
     */
    public SubmissionResponse saveSubmission(
            String username,
            String problemSlug,
            String language,
            String code,
            String verdict,
            Long runtime,
            Integer passedTestCases,
            Integer totalTestCases,
            String errorMessage) {
        
        // Find user and problem
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        Problem problem = problemRepository.findBySlug(problemSlug)
                .orElseThrow(() -> new RuntimeException("Problem not found"));
        
        // Create and save submission entity
        Submission submission = Submission.builder()
                .user(user)
                .problem(problem)
                .language(Submission.Language.valueOf(language.toUpperCase()))
                .code(code)
                .verdict(Verdict.valueOf(verdict))
                .runtime(runtime)
                .passedTestCases(passedTestCases)
                .totalTestCases(totalTestCases)
                .errorMessage(errorMessage)
                .submittedAt(LocalDateTime.now())
                .build();
        
        submission = submissionRepository.save(submission);
        
        // Return response DTO
        return convertToResponse(submission);
    }
    
    /**
     * Get submission history for current user.
     * 
     * @param username Username to get submissions for
     * @param pageable Pagination parameters
     * @return Page of SubmissionResponse objects
     */
    public Page<SubmissionResponse> getUserSubmissions(String username, Pageable pageable) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        Page<Submission> submissions = submissionRepository.findByUserId(user.getId(), pageable);
        return submissions.map(this::convertToResponse);
    }
    
    /**
     * Get single submission by ID.
     * 
     * @param submissionId The submission ID
     * @return SubmissionResponse with submission details
     */
    public SubmissionResponse getSubmission(Long submissionId) {
        Submission submission = submissionRepository.findById(submissionId)
                .orElseThrow(() -> new RuntimeException("Submission not found"));
        
        return convertToResponse(submission);
    }
    
    /**
     * Convert Submission entity to SubmissionResponse DTO.
     * 
     * @param submission The submission entity
     * @return SubmissionResponse DTO
     */
    private SubmissionResponse convertToResponse(Submission submission) {
        return SubmissionResponse.builder()
                .id(submission.getId())
                .userId(submission.getUser().getId())
                .problemId(submission.getProblem().getId())
                .problemSlug(submission.getProblem().getSlug())
                .language(submission.getLanguage().toString())
                .verdict(submission.getVerdict().toString())
                .runtime(submission.getRuntime())
                .passedTestCases(submission.getPassedTestCases())
                .totalTestCases(submission.getTotalTestCases())
                .errorMessage(submission.getErrorMessage())
                .submittedAt(submission.getSubmittedAt())
                .build();
    }
}

