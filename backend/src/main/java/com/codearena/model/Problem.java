package com.codearena.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Problem entity representing a coding challenge on the platform.
 * Contains problem details, metadata, and relationships to test cases and submissions.
 */
@Entity
@Table(name = "problems", uniqueConstraints = {
    @UniqueConstraint(columnNames = "slug")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Problem {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, length = 200)
    private String title;
    
    @Column(nullable = false, unique = true, length = 200)
    private String slug;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Difficulty difficulty;
    
    @Column(columnDefinition = "TEXT")
    private String tags; // Stored as comma-separated values
    
    @Column(columnDefinition = "TEXT", nullable = false)
    private String description; // Full markdown content
    
    @Column(columnDefinition = "TEXT")
    private String constraints;
    
    @Column(columnDefinition = "TEXT")
    private String examples; // JSON array of {input, output, explanation}
    
    @Column(columnDefinition = "TEXT")
    private String hints; // JSON array of hint strings
    
    @Column(nullable = false)
    @Builder.Default
    private Boolean isPremium = false;
    
    @Column
    @Builder.Default
    private Double acceptanceRate = 0.0;
    
    @Column(nullable = false)
    @Builder.Default
    private Boolean isActive = true;
    
    @Column(nullable = false, updatable = false)
    @Builder.Default
    private LocalDateTime createdAt = LocalDateTime.now();
    
    @OneToMany(mappedBy = "problem", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<TestCase> testCases = new ArrayList<>();
    
    @OneToMany(mappedBy = "problem", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<StarterCode> starterCodes = new ArrayList<>();
    
    @OneToMany(mappedBy = "problem", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Submission> submissions = new ArrayList<>();
    
    @OneToMany(mappedBy = "problem", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<ProblemSolved> solvedBy = new ArrayList<>();
    
    public enum Difficulty {
        EASY, MEDIUM, HARD
    }
}

