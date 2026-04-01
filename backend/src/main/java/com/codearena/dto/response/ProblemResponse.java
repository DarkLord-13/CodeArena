package com.codearena.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
import java.util.List;

/**
 * ProblemResponse DTO for returning problem information to clients.
 * Includes all problem details, test cases, and starter code templates.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProblemResponse {
    
    private Long id;
    private String title;
    private String slug;
    private String difficulty;
    private List<String> tags;
    private String description;
    private String constraints;
    private String examples;
    private String hints;
    private Boolean isPremium;
    private Double acceptanceRate;
    private Boolean isActive;
    private LocalDateTime createdAt;
    private Boolean isSolved;
    private Boolean isAttempted;
    private List<TestCaseResponse> testCases;
    private List<StarterCodeResponse> starterCodes;
}

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
class TestCaseResponse {
    private Long id;
    private String input;
    private String expectedOutput;
    private Boolean isHidden;
}

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
class StarterCodeResponse {
    private Long id;
    private String language;
    private String code;
}
