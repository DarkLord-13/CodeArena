package com.codearena.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * RunCodeRequest DTO for running code against visible test cases.
 * Contains user code and problem identifier.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RunCodeRequest {
    
    @NotBlank(message = "Problem slug is required")
    private String problemSlug;
    
    @NotBlank(message = "Code is required")
    private String code;
    
    @NotBlank(message = "Language is required")
    private String language;
}

