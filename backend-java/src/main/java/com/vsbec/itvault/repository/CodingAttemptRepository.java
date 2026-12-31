package com.vsbec.itvault.repository;

import com.vsbec.itvault.entity.CodingAttempt;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CodingAttemptRepository extends JpaRepository<CodingAttempt, UUID> {
    Optional<CodingAttempt> findByAssessmentIdAndStudentId(UUID assessmentId, UUID studentId);
    List<CodingAttempt> findByAssessmentIdOrderByStartedAtDesc(UUID assessmentId);
}
