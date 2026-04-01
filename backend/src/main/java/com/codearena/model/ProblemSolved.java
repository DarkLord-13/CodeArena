package com.codearena.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

/**
 * ProblemSolved entity tracking which users have solved which problems.
 * Maintains a unique constraint per user-problem pair with solved timestamp.
 */
@Entity
@Table(name = "problems_solved", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"user_id", "problem_id"})
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProblemSolved {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "problem_id", nullable = false)
    private Problem problem;
    
    @Column(nullable = false, updatable = false)
    @Builder.Default
    private LocalDateTime solvedAt = LocalDateTime.now();
}

