package com.codearena.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

/**
 * Submission entity storing code submissions and their judging results.
 * Tracks verdict, test case results, runtime, and submission timestamp.
 */
@Entity
@Table(name = "submissions")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Submission {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "problem_id", nullable = false)
    private Problem problem;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Language language;
    
    @Column(columnDefinition = "TEXT", nullable = false)
    private String code;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private Verdict verdict = Verdict.PENDING;
    
    @Column
    @Builder.Default
    private Long runtime = 0L; // milliseconds
    
    @Column
    @Builder.Default
    private Integer passedTestCases = 0;
    
    @Column
    @Builder.Default
    private Integer totalTestCases = 0;
    
    @Column(columnDefinition = "TEXT")
    private String errorMessage; // For compilation/runtime errors
    
    @Column(nullable = false, updatable = false)
    @Builder.Default
    private LocalDateTime submittedAt = LocalDateTime.now();
    
    public enum Language {
        PYTHON, JAVASCRIPT, CPP, JAVA
    }
    
    public enum Verdict {
        PENDING, ACCEPTED, WRONG_ANSWER, RUNTIME_ERROR, 
        TIME_LIMIT_EXCEEDED, COMPILATION_ERROR
    }
}

