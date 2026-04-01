package com.codearena.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

/**
 * SubmissionResponse DTO for returning submission information to clients.
 * Includes verdict, test case results, runtime, and error messages.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SubmissionResponse {
    
    private Long id;
    private Long userId;
    private Long problemId;
    private String problemSlug;
    private String language;
    private String verdict;
    private Long runtime;
    private Integer passedTestCases;
    private Integer totalTestCases;
    private String errorMessage;
    private LocalDateTime submittedAt;
}
