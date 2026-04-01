package com.codearena.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * StarterCode entity storing language-specific starter code templates for each problem.
 * Allows users to begin coding with appropriate boilerplate for their chosen language.
 */
@Entity
@Table(name = "starter_codes", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"problem_id", "language"})
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StarterCode {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "problem_id", nullable = false)
    private Problem problem;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Language language;
    
    @Column(columnDefinition = "TEXT", nullable = false)
    private String code;
    
    public enum Language {
        PYTHON, JAVASCRIPT, CPP, JAVA
    }
}

