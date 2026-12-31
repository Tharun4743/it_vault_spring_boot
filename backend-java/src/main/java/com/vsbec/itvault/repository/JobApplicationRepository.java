package com.vsbec.itvault.repository;

import com.vsbec.itvault.entity.JobApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface JobApplicationRepository extends JpaRepository<JobApplication, UUID> {
    List<JobApplication> findByPostingIdOrderByCreatedAtDesc(UUID postingId);
    List<JobApplication> findByStudentIdOrderByCreatedAtDesc(UUID studentId);
    Optional<JobApplication> findByPostingIdAndStudentId(UUID postingId, UUID studentId);
}
