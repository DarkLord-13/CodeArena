package com.codearena.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * CreateProblemRequest DTO for creating new problems.
 * Contains all required information for a new problem definition.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateProblemRequest {
    
    @NotBlank(message = "Title is required")
    private String title;
    
    @NotBlank(message = "Slug is required")
    private String slug;
    
    @NotBlank(message = "Difficulty is required")
    private String difficulty;
    
    @NotBlank(message = "Description is required")
    private String description;
    
    private String tags;
    private String constraints;
    private String examples;
    private String hints;
    
    @NotNull(message = "isPremium flag is required")
    private Boolean isPremium;
}

