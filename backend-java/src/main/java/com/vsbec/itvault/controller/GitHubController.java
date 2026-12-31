package com.vsbec.itvault.controller;

import com.vsbec.itvault.entity.CodingTarget;
import com.vsbec.itvault.integration.GitHubSyncService;
import com.vsbec.itvault.repository.CodingTargetRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api")
public class GitHubController {

    private final CodingTargetRepository targetRepository;
    private final GitHubSyncService gitHubSyncService;
    private final com.vsbec.itvault.repository.UserRepository userRepository;

    public GitHubController(CodingTargetRepository targetRepository,
                            GitHubSyncService gitHubSyncService,
                            com.vsbec.itvault.repository.UserRepository userRepository) {
        this.targetRepository = targetRepository;
        this.gitHubSyncService = gitHubSyncService;
        this.userRepository = userRepository;
    }

    @GetMapping("/github/daily-commits/date/{date}")
    public ResponseEntity<List<CodingTarget>> dailyCommits(@PathVariable String date) {
        return ResponseEntity.ok(targetRepository.findByPlatformOrderByCreatedAtDesc("GITHUB"));
    }

    @GetMapping("/github/progress/weekly")
    public ResponseEntity<List<CodingTarget>> weeklyProgress() {
        return ResponseEntity.ok(targetRepository.findByPlatformOrderByCreatedAtDesc("GITHUB"));
    }

    @GetMapping("/github/stats")
    public ResponseEntity<Map<String, Object>> stats() {
        return ResponseEntity.ok(Map.of(
                "targets_count", targetRepository.findByPlatformOrderByCreatedAtDesc("GITHUB").size(),
                "token_configured", gitHubSyncService.isConfigured()
        ));
    }

    @PostMapping("/github/sync/daily-commits/{studentId}")
    public ResponseEntity<Map<String, Object>> syncDailyCommits(@PathVariable UUID studentId) {
        var user = userRepository.findById(studentId).orElse(null);
        String githubUrl = user != null ? user.getGithubUrl() : null;
        int eventCount = 0;
        if (githubUrl != null && !githubUrl.isBlank()) {
            String username = githubUrl.replaceAll("/+$", "");
            if (username.contains("/")) {
                username = username.substring(username.lastIndexOf('/') + 1);
            }
            eventCount = gitHubSyncService.fetchRecentEvents(username).size();
        }
        return ResponseEntity.ok(Map.of(
                "synced", true,
                "student_id", studentId,
                "recent_events", eventCount,
                "timestamp", Instant.now().toString()
        ));
    }

    @GetMapping("/github/targets")
    public ResponseEntity<List<CodingTarget>> listTargets() {
        return ResponseEntity.ok(targetRepository.findByPlatformOrderByCreatedAtDesc("GITHUB"));
    }

    @PostMapping("/github/targets")
    @PreAuthorize("hasAnyRole('SUPREME_ADMIN','HOD','CLASS_ADVISOR')")
    public ResponseEntity<CodingTarget> createTarget(@RequestBody CodingTarget target) {
        target.setPlatform("GITHUB");
        return ResponseEntity.ok(targetRepository.save(target));
    }

    @DeleteMapping("/github/targets/{id}")
    @PreAuthorize("hasAnyRole('SUPREME_ADMIN','HOD','CLASS_ADVISOR')")
    public ResponseEntity<Map<String, Object>> deleteTarget(@PathVariable UUID id) {
        targetRepository.deleteById(id);
        return ResponseEntity.ok(Map.of("deleted", true, "id", id));
    }

    @GetMapping("/coding/progress/combined")
    public ResponseEntity<Map<String, Object>> combinedProgress() {
        return ResponseEntity.ok(Map.of(
                "leetcode", targetRepository.findByPlatformOrderByCreatedAtDesc("LEETCODE"),
                "github", targetRepository.findByPlatformOrderByCreatedAtDesc("GITHUB")
        ));
    }

    @GetMapping({"/github/export/daily", "/github/export/weekly", "/github/export/weekly-detailed", "/github/export/incomplete", "/coding/export-excel"})
    public ResponseEntity<String> exportCsv() {
        StringBuilder csv = new StringBuilder("title,target_count,due_date\n");
        for (CodingTarget t : targetRepository.findByPlatformOrderByCreatedAtDesc("GITHUB")) {
            csv.append(t.getTitle()).append(",").append(t.getTargetCount()).append(",").append(t.getDueDate() == null ? "" : t.getDueDate()).append("\n");
        }
        return ResponseEntity.ok(csv.toString());
    }
}
