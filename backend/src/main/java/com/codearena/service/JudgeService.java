package com.codearena.service;

import com.codearena.dto.response.JudgeResult;
import com.codearena.model.Problem;
import com.codearena.model.Submission;
import com.codearena.model.TestCase;
import com.codearena.repository.ProblemRepository;
import com.codearena.repository.TestCaseRepository;
import com.codearena.util.PistonClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * JudgeService handles code execution and judgment against test cases.
 * Integrates with Piston API for multi-language code execution.
 */
@Service
public class JudgeService {
    
    @Autowired
    private PistonClient pistonClient;
    
    @Autowired
    private ProblemRepository problemRepository;
    
    @Autowired
    private TestCaseRepository testCaseRepository;
    
    /**
     * Execute code against visible test cases for quick feedback.
     * Returns detailed results for each test case.
     * 
     * @param code The user-submitted code
     * @param language Programming language
     * @param problemSlug Problem identifier
     * @return JudgeResult with execution details
     */
    public JudgeResult runCode(String code, String language, String problemSlug) {
        // Find problem by slug
        Problem problem = problemRepository.findBySlug(problemSlug)
                .orElseThrow(() -> new RuntimeException("Problem not found"));
        
        // Get visible test cases only
        List<TestCase> testCases = testCaseRepository.findByProblemIdAndIsHiddenFalse(problem.getId());
        
        // Execute against each test case and collect results
        return executeCode(code, language, testCases, false);
    }
    
    /**
     * Execute code against all test cases (visible + hidden) for final judgment.
     * Only called during submission, not for "run" operations.
     * 
     * @param code The user-submitted code
     * @param language Programming language
     * @param problemSlug Problem identifier
     * @return JudgeResult with final verdict
     */
    public JudgeResult judgeCode(String code, String language, String problemSlug) {
        // Find problem by slug
        Problem problem = problemRepository.findBySlug(problemSlug)
                .orElseThrow(() -> new RuntimeException("Problem not found"));
        
        // Get all test cases (including hidden ones)
        List<TestCase> testCases = testCaseRepository.findByProblemId(problem.getId());
        
        // Execute against each test case and collect results
        return executeCode(code, language, testCases, true);
    }
    
    /**
     * Execute code against test cases using Piston API.
     * Determines verdict based on test case results.
     * 
     * @param code User code to execute
     * @param language Programming language
     * @param testCases List of test cases to run against
     * @param isSubmission true for final judgment, false for run/preview
     * @return JudgeResult with detailed execution information
     */
    private JudgeResult executeCode(String code, String language, List<TestCase> testCases, boolean isSubmission) {
        JudgeResult result = new JudgeResult();
        List<JudgeResult.TestCaseDetail> testCaseDetailList = new ArrayList<>();
        
        int passedCount = 0;
        long totalRuntime = 0;
        String errorMessage = null;
        String verdict = "ACCEPTED";
        
        // Execute against each test case
        for (int i = 0; i < testCases.size(); i++) {
            TestCase testCase = testCases.get(i);
            
            try {
                // Execute code with test case input via Piston API
                long startTime = System.currentTimeMillis();
                PistonClient.PistonResponse response = pistonClient.execute(language, code, testCase.getInput());
                long endTime = System.currentTimeMillis();
                totalRuntime += (endTime - startTime);
                
                // Check if compilation or runtime error
                if (response.getStderr() != null && !response.getStderr().isEmpty()) {
                    verdict = "COMPILATION_ERROR";
                    errorMessage = response.getStderr();
                    testCaseDetailList.add(JudgeResult.TestCaseDetail.builder()
                            .testCaseIndex(i)
                            .input(testCase.getInput())
                            .expectedOutput(testCase.getExpectedOutput())
                            .actualOutput(response.getStdout())
                            .passed(false)
                            .error(response.getStderr())
                            .build());
                    continue;
                }
                
                // Compare output with expected output (trim whitespace)
                String actualOutput = response.getStdout() != null ? response.getStdout().trim() : "";
                String expectedOutput = testCase.getExpectedOutput().trim();
                boolean testPassed = actualOutput.equals(expectedOutput);
                
                if (testPassed) {
                    passedCount++;
                } else {
                    // Mark as wrong answer if first test case fails and verdict not already set to error
                    if (verdict.equals("ACCEPTED")) {
                        verdict = "WRONG_ANSWER";
                    }
                }
                
                // Record test case detail
                testCaseDetailList.add(JudgeResult.TestCaseDetail.builder()
                        .testCaseIndex(i)
                        .input(testCase.getInput())
                        .expectedOutput(expectedOutput)
                        .actualOutput(actualOutput)
                        .passed(testPassed)
                        .build());
                
            } catch (Exception e) {
                verdict = "RUNTIME_ERROR";
                errorMessage = e.getMessage();
                testCaseDetailList.add(JudgeResult.TestCaseDetail.builder()
                        .testCaseIndex(i)
                        .input(testCase.getInput())
                        .expectedOutput(testCase.getExpectedOutput())
                        .passed(false)
                        .error(e.getMessage())
                        .build());
            }
        }
        
        // Build result
        result.setVerdict(verdict);
        result.setPassedTestCases(passedCount);
        result.setTotalTestCases(testCases.size());
        result.setRuntime(totalRuntime);
        result.setErrorMessage(errorMessage);
        result.setTestCaseDetails(testCaseDetailList.toArray(new JudgeResult.TestCaseDetail[0]));
        
        return result;
    }
}

