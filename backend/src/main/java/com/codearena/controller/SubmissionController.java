package com.codearena.controller;

import com.codearena.dto.request.RunCodeRequest;
import com.codearena.dto.request.SubmitCodeRequest;
import com.codearena.dto.response.JudgeResult;
import com.codearena.dto.response.SubmissionResponse;
import com.codearena.service.JudgeService;
import com.codearena.service.SubmissionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

/**
 * SubmissionController handles code execution and submission endpoints.
 * Provides run and submit operations for code problems.
 */
@RestController
@RequestMapping("/api/submissions")
@CrossOrigin(origins = {"http://localhost:5173", "http://localhost:3000"})
public class SubmissionController {
    
    @Autowired
    private JudgeService judgeService;
    
    @Autowired
    private SubmissionService submissionService;
    
    /**
     * Execute code against visible test cases for quick feedback.
     * Does not save submission to database.
     * 
     * POST /api/submissions/run
     * 
     * @param request RunCodeRequest with code and problem slug
     * @return JudgeResult with test case results
     */
    @PostMapping("/run")
    public ResponseEntity<JudgeResult> runCode(@Valid @RequestBody RunCodeRequest request) {
        JudgeResult result = judgeService.runCode(
                request.getCode(),
                request.getLanguage(),
                request.getProblemSlug()
        );
        return ResponseEntity.ok(result);
    }
    
    /**
     * Submit code for final judgment against all test cases.
     * Saves submission to database and marks problem as solved if accepted.
     * 
     * POST /api/submissions/submit
     * 
     * @param request SubmitCodeRequest with code and problem slug
     * @return SubmissionResponse with final verdict
     */
    @PostMapping("/submit")
    public ResponseEntity<SubmissionResponse> submitCode(@Valid @RequestBody SubmitCodeRequest request) {
        // Get current user
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        
        // Judge the code
        JudgeResult judgeResult = judgeService.judgeCode(
                request.getCode(),
                request.getLanguage(),
                request.getProblemSlug()
        );
        
        // Save submission
        SubmissionResponse submission = submissionService.saveSubmission(
                username,
                request.getProblemSlug(),
                request.getLanguage(),
                request.getCode(),
                judgeResult.getVerdict(),
                judgeResult.getRuntime(),
                judgeResult.getPassedTestCases(),
                judgeResult.getTotalTestCases(),
                judgeResult.getErrorMessage()
        );
        
        return new ResponseEntity<>(submission, HttpStatus.CREATED);
    }
    
    /**
     * Get current user's submission history.
     * 
     * GET /api/submissions/mine?page=0&size=20
     * 
     * @param page Page number
     * @param size Page size
     * @return Paginated list of user's submissions
     */
    @GetMapping("/mine")
    public ResponseEntity<Page<SubmissionResponse>> getUserSubmissions(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        
        // Get current user
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        
        Pageable pageable = PageRequest.of(page, size);
        Page<SubmissionResponse> submissions = submissionService.getUserSubmissions(username, pageable);
        return ResponseEntity.ok(submissions);
    }
    
    /**
     * Get single submission by ID.
     * 
     * GET /api/submissions/:id
     * 
     * @param id Submission ID
     * @return Submission details
     */
    @GetMapping("/{id}")
    public ResponseEntity<SubmissionResponse> getSubmission(@PathVariable Long id) {
        SubmissionResponse submission = submissionService.getSubmission(id);
        return ResponseEntity.ok(submission);
    }
}

