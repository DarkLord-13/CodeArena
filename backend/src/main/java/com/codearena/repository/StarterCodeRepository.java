package com.codearena.repository;

import com.codearena.model.StarterCode;
import com.codearena.model.StarterCode.Language;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

/**
 * Repository interface for StarterCode entity providing database operations.
 * Supports querying starter code templates by problem and language.
 */
@Repository
public interface StarterCodeRepository extends JpaRepository<StarterCode, Long> {
    Optional<StarterCode> findByProblemIdAndLanguage(Long problemId, Language language);
}

