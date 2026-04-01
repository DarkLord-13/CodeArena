package com.codearena.repository;

import com.codearena.model.TestCase;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * Repository interface for TestCase entity providing database operations.
 * Supports querying test cases by problem and visibility status.
 */
@Repository
public interface TestCaseRepository extends JpaRepository<TestCase, Long> {
    List<TestCase> findByProblemId(Long problemId);
    List<TestCase> findByProblemIdAndIsHiddenFalse(Long problemId);
}

