package com.vsbec.itvault.repository;

import com.vsbec.itvault.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface TaskRepository extends JpaRepository<Task, UUID> {
    List<Task> findByStatusOrderByCreatedAtDesc(String status);
    List<Task> findByDepartmentIdOrderByCreatedAtDesc(UUID departmentId);
    List<Task> findAllByOrderByCreatedAtDesc();
    long countByStatus(String status);
}
