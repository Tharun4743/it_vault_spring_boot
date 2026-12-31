package com.vsbec.itvault.repository;

import com.vsbec.itvault.entity.CodingAssessment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface CodingAssessmentRepository extends JpaRepository<CodingAssessment, UUID> {
    List<CodingAssessment> findByStatusOrderByCreatedAtDesc(String status);
    List<CodingAssessment> findByCreatedByOrderByCreatedAtDesc(UUID createdBy);
}
