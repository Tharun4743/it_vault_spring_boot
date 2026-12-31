package com.vsbec.itvault.repository;

import com.vsbec.itvault.entity.CodingQuestion;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface CodingQuestionRepository extends JpaRepository<CodingQuestion, UUID> {
    List<CodingQuestion> findByAssessmentIdOrderByCreatedAtAsc(UUID assessmentId);
}
