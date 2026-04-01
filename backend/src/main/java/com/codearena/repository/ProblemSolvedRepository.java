package com.codearena.repository;

import com.codearena.model.ProblemSolved;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

/**
 * Repository interface for ProblemSolved entity providing database operations.
 * Tracks user-problem solving relationships and provides statistics queries.
 */
@Repository
public interface ProblemSolvedRepository extends JpaRepository<ProblemSolved, Long> {
    Optional<ProblemSolved> findByUserIdAndProblemId(Long userId, Long problemId);
    
    @Query("SELECT COUNT(ps) FROM ProblemSolved ps WHERE ps.user.id = :userId")
    int countSolvedByUser(@Param("userId") Long userId);
    
    @Query("SELECT COUNT(ps) FROM ProblemSolved ps WHERE ps.user.id = :userId AND ps.problem.difficulty = 'EASY'")
    int countEasySolvedByUser(@Param("userId") Long userId);
    
    @Query("SELECT COUNT(ps) FROM ProblemSolved ps WHERE ps.user.id = :userId AND ps.problem.difficulty = 'MEDIUM'")
    int countMediumSolvedByUser(@Param("userId") Long userId);
    
    @Query("SELECT COUNT(ps) FROM ProblemSolved ps WHERE ps.user.id = :userId AND ps.problem.difficulty = 'HARD'")
    int countHardSolvedByUser(@Param("userId") Long userId);
    
    List<ProblemSolved> findByUserIdOrderBySolvedAtDesc(Long userId);
}

