package com.vsbec.itvault.controller;

import com.vsbec.itvault.entity.TaskSubmission;
import com.vsbec.itvault.entity.User;
import com.vsbec.itvault.exception.ResourceNotFoundException;
import com.vsbec.itvault.repository.AcademicClassRepository;
import com.vsbec.itvault.repository.DepartmentRepository;
import com.vsbec.itvault.repository.TaskRepository;
import com.vsbec.itvault.repository.TaskSubmissionRepository;
import com.vsbec.itvault.repository.UserRepository;
import com.vsbec.itvault.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api")
public class BootstrapController {

    private final UserRepository userRepository;
    private final DepartmentRepository departmentRepository;
    private final AcademicClassRepository classRepository;
    private final TaskRepository taskRepository;
    private final TaskSubmissionRepository submissionRepository;
    private final AuthService authService;

    public BootstrapController(UserRepository userRepository,
                               DepartmentRepository departmentRepository,
                               AcademicClassRepository classRepository,
                               TaskRepository taskRepository,
                               TaskSubmissionRepository submissionRepository,
                               AuthService authService) {
        this.userRepository = userRepository;
        this.departmentRepository = departmentRepository;
        this.classRepository = classRepository;
        this.taskRepository = taskRepository;
        this.submissionRepository = submissionRepository;
        this.authService = authService;
    }

    @GetMapping({"/bootstrap", "/refresh"})
    public ResponseEntity<Map<String, Object>> bootstrap(Authentication auth) {
        UUID userId = (UUID) auth.getPrincipal();
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        return ResponseEntity.ok(Map.of(
                "user", authService.toSafeUserMap(user),
                "departments", departmentRepository.findAll(),
                "classes", classRepository.findAll(),
                "tasks", taskRepository.findAllByOrderByCreatedAtDesc()
        ));
    }

    @GetMapping("/stats/student")
    public ResponseEntity<Map<String, Object>> studentStats(Authentication auth) {
        UUID userId = (UUID) auth.getPrincipal();
        List<TaskSubmission> subs = submissionRepository.findByUserId(userId);
        long verified = subs.stream().filter(s -> "VERIFIED".equalsIgnoreCase(s.getStatus())).count();
        long submitted = subs.stream().filter(s -> "SUBMITTED".equalsIgnoreCase(s.getStatus())
                || "COORDINATOR_APPROVED".equalsIgnoreCase(s.getStatus())
                || "ADVISOR_APPROVED".equalsIgnoreCase(s.getStatus())).count();
        long rejected = subs.stream().filter(s -> "REJECTED".equalsIgnoreCase(s.getStatus())).count();
        return ResponseEntity.ok(Map.of(
                "total_tasks", taskRepository.countByStatus("OPEN"),
                "verified_count", verified,
                "pending_review_count", submitted,
                "rejected_count", rejected
        ));
    }

    @GetMapping("/tasks/meta/options")
    public ResponseEntity<Map<String, Object>> taskMetaOptions() {
        return ResponseEntity.ok(Map.of(
                "departments", departmentRepository.findAll(),
                "classes", classRepository.findAll(),
                "categories", List.of("CODING", "CERTIFICATION", "PROJECT", "SEMINAR", "ASSIGNMENT", "OTHER")
        ));
    }
}
