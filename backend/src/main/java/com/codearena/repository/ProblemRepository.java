package com.codearena.repository;

import com.codearena.model.Problem;
import com.codearena.model.Problem.Difficulty;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.Optional;

/**
 * Repository interface for Problem entity providing database operations and custom queries.
 * Supports filtering by difficulty, tags, and title search.
 */
@Repository
public interface ProblemRepository extends JpaRepository<Problem, Long> {
    Optional<Problem> findBySlug(String slug);
    
    Page<Problem> findByDifficulty(Difficulty difficulty, Pageable pageable);
    
    Page<Problem> findByIsActive(Boolean isActive, Pageable pageable);
    
    @Query("SELECT p FROM Problem p WHERE p.isActive = true AND " +
           "(:difficulty IS NULL OR p.difficulty = :difficulty) AND " +
           "(:title IS NULL OR LOWER(p.title) LIKE LOWER(CONCAT('%', :title, '%')))")
    Page<Problem> findProblems(
        @Param("difficulty") Difficulty difficulty,
        @Param("title") String title,
        Pageable pageable
    );
    
    @Query("SELECT p FROM Problem p WHERE p.isActive = true")
    Page<Problem> findAllActive(Pageable pageable);
}

