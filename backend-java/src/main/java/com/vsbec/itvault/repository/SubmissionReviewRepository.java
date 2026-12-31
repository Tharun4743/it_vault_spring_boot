package com.vsbec.itvault.repository;

import com.vsbec.itvault.entity.SubmissionReview;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface SubmissionReviewRepository extends JpaRepository<SubmissionReview, UUID> {
    List<SubmissionReview> findBySubmissionIdOrderByCreatedAtDesc(UUID submissionId);
}
