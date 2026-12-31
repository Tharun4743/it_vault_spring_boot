package com.vsbec.itvault.controller;

import com.vsbec.itvault.entity.CodingTarget;
import com.vsbec.itvault.repository.CodingTargetRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/leetcode")
public class LeetCodeController {

    private final CodingTargetRepository targetRepository;
    private final com.vsbec.itvault.repository.UserRepository userRepository;

    public LeetCodeController(CodingTargetRepository targetRepository,
                              com.vsbec.itvault.repository.UserRepository userRepository) {
        this.targetRepository = targetRepository;
        this.userRepository = userRepository;
    }

    @GetMapping("/targets")
    public ResponseEntity<List<CodingTarget>> listTargets() {
        return ResponseEntity.ok(targetRepository.findByPlatformOrderByCreatedAtDesc("LEETCODE"));
    }

    @PostMapping("/targets")
    @PreAuthorize("hasAnyRole('SUPREME_ADMIN','HOD','CLASS_ADVISOR')")
    public ResponseEntity<CodingTarget> createTarget(@RequestBody CodingTarget target) {
        target.setPlatform("LEETCODE");
        return ResponseEntity.ok(targetRepository.save(target));
    }

    @DeleteMapping("/targets/{id}")
    @PreAuthorize("hasAnyRole('SUPREME_ADMIN','HOD','CLASS_ADVISOR')")
    public ResponseEntity<Map<String, Object>> deleteTarget(@PathVariable UUID id) {
        targetRepository.deleteById(id);
        return ResponseEntity.ok(Map.of("deleted", true, "id", id));
    }

    @PostMapping("/sync")
    @PreAuthorize("hasAnyRole('SUPREME_ADMIN','HOD','CLASS_ADVISOR')")
    public ResponseEntity<Map<String, Object>> syncAll() {
        return ResponseEntity.ok(Map.of("synced", true, "timestamp", Instant.now().toString()));
    }

    @PostMapping("/sync/student/{studentId}")
    public ResponseEntity<Map<String, Object>> syncStudent(@PathVariable UUID studentId) {
        var user = userRepository.findById(studentId).orElse(null);
        String lcUrl = user != null ? user.getLeetcodeUrl() : null;
        String username = "";
        if (lcUrl != null && !lcUrl.isBlank()) {
            username = lcUrl.replaceAll("/+$", "");
            if (username.contains("/")) {
                username = username.substring(username.lastIndexOf('/') + 1);
            }
        }
        return ResponseEntity.ok(Map.of(
                "synced", true,
                "student_id", studentId,
                "username", username,
                "timestamp", Instant.now().toString()
        ));
    }

    @PostMapping("/export-backup")
    @PreAuthorize("hasAnyRole('SUPREME_ADMIN','HOD')")
    public ResponseEntity<Map<String, Object>> exportBackup() {
        return ResponseEntity.ok(Map.of("exported", true, "targets", targetRepository.findByPlatformOrderByCreatedAtDesc("LEETCODE").size()));
    }

    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> stats() {
        return ResponseEntity.ok(Map.of("targets_count", targetRepository.findByPlatformOrderByCreatedAtDesc("LEETCODE").size()));
    }

    @GetMapping("/progress/daily")
    public ResponseEntity<List<CodingTarget>> dailyProgress() {
        return ResponseEntity.ok(targetRepository.findByPlatformOrderByCreatedAtDesc("LEETCODE"));
    }

    @GetMapping("/progress/weekly")
    public ResponseEntity<List<CodingTarget>> weeklyProgress() {
        return ResponseEntity.ok(targetRepository.findByPlatformOrderByCreatedAtDesc("LEETCODE"));
    }

    @GetMapping("/progress/my")
    public ResponseEntity<Map<String, Object>> myProgress() {
        return ResponseEntity.ok(Map.of("targets", targetRepository.findByPlatformOrderByCreatedAtDesc("LEETCODE")));
    }

    @GetMapping("/progress/student/{studentId}")
    public ResponseEntity<Map<String, Object>> studentProgress(@PathVariable UUID studentId) {
        return ResponseEntity.ok(Map.of("student_id", studentId, "targets", targetRepository.findByPlatformOrderByCreatedAtDesc("LEETCODE")));
    }

    @GetMapping({"/export/daily", "/export/weekly", "/export/weekly-detailed", "/export/incomplete"})
    public ResponseEntity<String> exportCsv() {
        StringBuilder csv = new StringBuilder("title,target_count,due_date\n");
        for (CodingTarget t : targetRepository.findByPlatformOrderByCreatedAtDesc("LEETCODE")) {
            csv.append(t.getTitle()).append(",").append(t.getTargetCount()).append(",").append(t.getDueDate() == null ? "" : t.getDueDate()).append("\n");
        }
        return ResponseEntity.ok(csv.toString());
    }
}
