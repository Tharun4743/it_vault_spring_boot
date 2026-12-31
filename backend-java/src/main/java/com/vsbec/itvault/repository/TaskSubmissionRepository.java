package com.vsbec.itvault.repository;

import com.vsbec.itvault.entity.TaskSubmission;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TaskSubmissionRepository extends JpaRepository<TaskSubmission, UUID> {
    Optional<TaskSubmission> findByTaskIdAndUserId(UUID taskId, UUID userId);
    List<TaskSubmission> findByTaskId(UUID taskId);
    List<TaskSubmission> findByUserId(UUID userId);
    List<TaskSubmission> findByStatus(String status);
    Optional<TaskSubmission> findFirstByProofFileHashAndTaskId(String proofFileHash, UUID taskId);
    long countByStatus(String status);
    long countByTaskIdAndStatus(UUID taskId, String status);
}
