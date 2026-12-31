package com.vsbec.itvault.repository;

import com.vsbec.itvault.entity.AssessmentSubmission;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface AssessmentSubmissionRepository extends JpaRepository<AssessmentSubmission, UUID> {
    List<AssessmentSubmission> findByStudentIdOrderBySubmittedAtDesc(UUID studentId);
    List<AssessmentSubmission> findAllByOrderBySubmittedAtDesc();
}
