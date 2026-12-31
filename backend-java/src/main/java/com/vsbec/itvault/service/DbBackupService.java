package com.vsbec.itvault.service;

import com.vsbec.itvault.repository.*;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Map;

@Service
public class DbBackupService {

    private final DepartmentRepository departmentRepository;
    private final AcademicClassRepository classRepository;
    private final UserRepository userRepository;
    private final TaskRepository taskRepository;
    private final TaskSubmissionRepository submissionRepository;

    public DbBackupService(DepartmentRepository departmentRepository,
                           AcademicClassRepository classRepository,
                           UserRepository userRepository,
                           TaskRepository taskRepository,
                           TaskSubmissionRepository submissionRepository) {
        this.departmentRepository = departmentRepository;
        this.classRepository = classRepository;
        this.userRepository = userRepository;
        this.taskRepository = taskRepository;
        this.submissionRepository = submissionRepository;
    }

    public Map<String, Object> createSnapshotSummary() {
        return Map.of(
                "timestamp", Instant.now().toString(),
                "departments", departmentRepository.count(),
                "classes", classRepository.count(),
                "users", userRepository.count(),
                "tasks", taskRepository.count(),
                "submissions", submissionRepository.count()
        );
    }
}
