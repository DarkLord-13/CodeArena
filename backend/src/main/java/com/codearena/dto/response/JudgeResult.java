package com.codearena.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * JudgeResult DTO for returning code execution results.
 * Contains detailed information about test case results.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JudgeResult {
    
    private String verdict;
    private Integer passedTestCases;
    private Integer totalTestCases;
    private Long runtime;
    private String output;
    private String errorMessage;
    private TestCaseDetail[] testCaseDetails;
    
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class TestCaseDetail {
        private Integer testCaseIndex;
        private String input;
        private String expectedOutput;
        private String actualOutput;
        private Boolean passed;
        private String error;
    }
}

