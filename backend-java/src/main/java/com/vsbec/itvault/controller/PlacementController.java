package com.vsbec.itvault.controller;

import com.vsbec.itvault.entity.TaskSubmission;
import com.vsbec.itvault.repository.JobPostingRepository;
import com.vsbec.itvault.repository.TaskRepository;
import com.vsbec.itvault.repository.TaskSubmissionRepository;
import com.vsbec.itvault.repository.UserRepository;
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
public class PlacementController {

    private final UserRepository userRepository;
    private final TaskRepository taskRepository;
    private final TaskSubmissionRepository submissionRepository;
    private final JobPostingRepository postingRepository;

    public PlacementController(UserRepository userRepository,
                               TaskRepository taskRepository,
                               TaskSubmissionRepository submissionRepository,
                               JobPostingRepository postingRepository) {
        this.userRepository = userRepository;
        this.taskRepository = taskRepository;
        this.submissionRepository = submissionRepository;
        this.postingRepository = postingRepository;
    }

    @GetMapping("/placement-stats")
    public ResponseEntity<Map<String, Object>> placementStats() {
        return ResponseEntity.ok(Map.of(
                "total_students", userRepository.countByRole("STUDENT"),
                "open_postings", postingRepository.findByStatusOrderByCreatedAtDesc("OPEN").size(),
                "total_tasks", taskRepository.count(),
                "verified_submissions", submissionRepository.countByStatus("VERIFIED")
        ));
    }

    @GetMapping("/placement/readiness-dashboard")
    public ResponseEntity<Map<String, Object>> readinessDashboard() {
        long totalStudents = userRepository.countByRole("STUDENT");
        long verified = submissionRepository.countByStatus("VERIFIED");
        return ResponseEntity.ok(Map.of(
                "total_students", totalStudents,
                "verified_submissions", verified,
                "open_postings", postingRepository.findByStatusOrderByCreatedAtDesc("OPEN").size()
        ));
    }

    @GetMapping("/placement/my-readiness")
    public ResponseEntity<Map<String, Object>> myReadiness(Authentication auth) {
        UUID userId = (UUID) auth.getPrincipal();
        List<TaskSubmission> subs = submissionRepository.findByUserId(userId);
        long verified = subs.stream().filter(s -> "VERIFIED".equalsIgnoreCase(s.getStatus())).count();
        long totalOpen = taskRepository.countByStatus("OPEN");
        double completionPct = totalOpen == 0 ? 0.0 : Math.min(100.0, (verified * 100.0) / totalOpen);
        return ResponseEntity.ok(Map.of(
                "verified_tasks", verified,
                "total_open_tasks", totalOpen,
                "readiness_score", Math.round(completionPct)
        ));
    }
}
