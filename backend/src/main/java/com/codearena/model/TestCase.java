package com.codearena.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * TestCase entity representing individual test cases for a problem.
 * Each test case contains input, expected output, and visibility flag.
 */
@Entity
@Table(name = "test_cases")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TestCase {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "problem_id", nullable = false)
    private Problem problem;
    
    @Column(columnDefinition = "TEXT", nullable = false)
    private String input;
    
    @Column(columnDefinition = "TEXT", nullable = false)
    private String expectedOutput;
    
    @Column(nullable = false)
    @Builder.Default
    private Boolean isHidden = false;
}

