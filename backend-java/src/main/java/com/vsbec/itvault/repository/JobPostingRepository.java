package com.vsbec.itvault.repository;

import com.vsbec.itvault.entity.JobPosting;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface JobPostingRepository extends JpaRepository<JobPosting, UUID> {
    List<JobPosting> findByStatusOrderByCreatedAtDesc(String status);
    List<JobPosting> findByCreatedByOrderByCreatedAtDesc(UUID createdBy);
}
