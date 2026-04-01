package com.codearena.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * AIExplainRequest DTO for requesting AI explanations of problems.
 * Contains the problem identifier to be explained.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AIExplainRequest {
    
    @NotBlank(message = "Problem slug is required")
    private String problemSlug;
}

