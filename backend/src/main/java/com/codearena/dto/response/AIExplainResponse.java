package com.codearena.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * AIExplainResponse DTO for returning AI-generated explanations.
 * Contains the Claude AI response formatted as markdown.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AIExplainResponse {
    
    private String explanation;
    private String problemSlug;
}

