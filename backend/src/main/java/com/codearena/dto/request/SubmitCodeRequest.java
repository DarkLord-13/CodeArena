package com.codearena.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * SubmitCodeRequest DTO for submitting code against all test cases for judging.
 * Includes user code, problem identifier, and selected language.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SubmitCodeRequest {
    
    @NotBlank(message = "Problem slug is required")
    private String problemSlug;
    
    @NotBlank(message = "Code is required")
    private String code;
    
    @NotBlank(message = "Language is required")
    private String language;
}

