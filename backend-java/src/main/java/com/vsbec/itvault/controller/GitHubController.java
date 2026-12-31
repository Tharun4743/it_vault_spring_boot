package com.vsbec.itvault.controller;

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

    @GetMapping("/github/daily-commits/date/{date}")
    public ResponseEntity<List<Map<String, Object>>> dailyCommits(@PathVariable String date) {
        return ResponseEntity.ok(List.of());
    }

    @GetMapping("/github/progress/weekly")
    public ResponseEntity<List<Map<String, Object>>> weeklyProgress() {
        return ResponseEntity.ok(List.of());
    }

    @GetMapping("/github/stats")
    public ResponseEntity<Map<String, Object>> stats() {
        return ResponseEntity.ok(Map.of("total_commits", 0, "active_students", 0));
    }

    @PostMapping("/github/sync/daily-commits/{studentId}")
    public ResponseEntity<Map<String, Object>> syncDailyCommits(@PathVariable UUID studentId) {
        return ResponseEntity.ok(Map.of("synced", true, "student_id", studentId, "timestamp", Instant.now().toString()));
    }

    @GetMapping("/github/targets")
    public ResponseEntity<List<Map<String, Object>>> listTargets() {
        return ResponseEntity.ok(List.of());
    }

    @PostMapping("/github/targets")
    @PreAuthorize("hasAnyRole('SUPREME_ADMIN','HOD','CLASS_ADVISOR')")
    public ResponseEntity<Map<String, Object>> createTarget(@RequestBody Map<String, Object> body) {
        return ResponseEntity.ok(Map.of("created", true, "target", body));
    }

    @DeleteMapping("/github/targets/{id}")
    @PreAuthorize("hasAnyRole('SUPREME_ADMIN','HOD','CLASS_ADVISOR')")
    public ResponseEntity<Map<String, Object>> deleteTarget(@PathVariable UUID id) {
        return ResponseEntity.ok(Map.of("deleted", true, "id", id));
    }

    @GetMapping("/coding/progress/combined")
    public ResponseEntity<Map<String, Object>> combinedProgress() {
        return ResponseEntity.ok(Map.of("leetcode", List.of(), "github", List.of()));
    }

    @GetMapping({"/github/export/daily", "/github/export/weekly", "/github/export/weekly-detailed", "/github/export/incomplete", "/coding/export-excel"})
    public ResponseEntity<String> exportCsv() {
        return ResponseEntity.ok("register_number,full_name,commits\n");
    }
}
