package com.codearena.repository;

import com.codearena.model.Submission;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * Repository interface for Submission entity providing database operations.
 * Supports querying submissions by user, problem, and verdict status.
 */
@Repository
public interface SubmissionRepository extends JpaRepository<Submission, Long> {
    Page<Submission> findByUserId(Long userId, Pageable pageable);
    
    List<Submission> findByUserIdAndProblemId(Long userId, Long problemId);
    
    Page<Submission> findByProblemId(Long problemId, Pageable pageable);
}

