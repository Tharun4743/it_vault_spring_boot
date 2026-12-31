package com.vsbec.itvault.controller;

import com.vsbec.itvault.integration.Judge0Service;
import com.vsbec.itvault.integration.TelegramService;
import com.vsbec.itvault.repository.TaskRepository;
import com.vsbec.itvault.repository.TaskSubmissionRepository;
import com.vsbec.itvault.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class HealthAndStatsController {

    private final UserRepository userRepository;
    private final TaskRepository taskRepository;
    private final TaskSubmissionRepository submissionRepository;
    private final TelegramService telegramService;
    private final Judge0Service judge0Service;

    public HealthAndStatsController(UserRepository userRepository,
                                    TaskRepository taskRepository,
                                    TaskSubmissionRepository submissionRepository,
                                    TelegramService telegramService,
                                    Judge0Service judge0Service) {
        this.userRepository = userRepository;
        this.taskRepository = taskRepository;
        this.submissionRepository = submissionRepository;
        this.telegramService = telegramService;
        this.judge0Service = judge0Service;
    }

    @GetMapping("/health")
    public ResponseEntity<Map<String, Object>> health() {
        return ResponseEntity.ok(Map.of(
                "status", "UP",
                "backend", "Spring Boot 3 (Java)",
                "telegram_configured", telegramService.isConfigured(),
                "judge0_configured", judge0Service.isConfigured()
        ));
    }

    @GetMapping("/stats/supreme")
    public ResponseEntity<Map<String, Object>> supremeStats() {
        return ResponseEntity.ok(buildStats());
    }

    @GetMapping("/stats/hod")
    public ResponseEntity<Map<String, Object>> hodStats() {
        return ResponseEntity.ok(buildStats());
    }

    @GetMapping("/stats/advisor")
    public ResponseEntity<Map<String, Object>> advisorStats() {
        return ResponseEntity.ok(buildStats());
    }

    @GetMapping("/stats/coordinator")
    public ResponseEntity<Map<String, Object>> coordinatorStats() {
        return ResponseEntity.ok(buildStats());
    }

    @GetMapping("/telegram/status")
    public ResponseEntity<Map<String, Object>> telegramStatus() {
        return ResponseEntity.ok(Map.of("configured", telegramService.isConfigured()));
    }

    public record CodeExecRequest(String sourceCode, int languageId, String stdin) {}

    @PostMapping("/coding/execute")
    public ResponseEntity<Map<String, Object>> executeCode(@RequestBody CodeExecRequest req) {
        return ResponseEntity.ok(judge0Service.executeCode(req.sourceCode(), req.languageId(), req.stdin()));
    }

    private Map<String, Object> buildStats() {
        return Map.of(
                "total_students", userRepository.countByRole("STUDENT"),
                "total_tasks", taskRepository.count(),
                "open_tasks", taskRepository.countByStatus("OPEN"),
                "submitted_count", submissionRepository.countByStatus("SUBMITTED"),
                "coordinator_approved_count", submissionRepository.countByStatus("COORDINATOR_APPROVED"),
                "advisor_approved_count", submissionRepository.countByStatus("ADVISOR_APPROVED"),
                "verified_count", submissionRepository.countByStatus("VERIFIED"),
                "rejected_count", submissionRepository.countByStatus("REJECTED")
        );
    }
}
