package com.example.techquive.repository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import com.example.techquive.model.Question;

public interface QuestionRepository extends JpaRepository<Question, Long> {
    @Query("SELECT q FROM Question q WHERE q.technology.id = :techId ORDER BY function('RAND')")
    Page<Question> findRandomByTechnology(@Param("techId") Long techId, Pageable pageable);
}

