package com.vsbec.itvault.controller;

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

    @GetMapping("/targets")
    public ResponseEntity<List<Map<String, Object>>> listTargets() {
        return ResponseEntity.ok(List.of());
    }

    @PostMapping("/targets")
    @PreAuthorize("hasAnyRole('SUPREME_ADMIN','HOD','CLASS_ADVISOR')")
    public ResponseEntity<Map<String, Object>> createTarget(@RequestBody Map<String, Object> body) {
        return ResponseEntity.ok(Map.of("created", true, "target", body));
    }

    @DeleteMapping("/targets/{id}")
    @PreAuthorize("hasAnyRole('SUPREME_ADMIN','HOD','CLASS_ADVISOR')")
    public ResponseEntity<Map<String, Object>> deleteTarget(@PathVariable UUID id) {
        return ResponseEntity.ok(Map.of("deleted", true, "id", id));
    }

    @PostMapping("/sync")
    @PreAuthorize("hasAnyRole('SUPREME_ADMIN','HOD','CLASS_ADVISOR')")
    public ResponseEntity<Map<String, Object>> syncAll() {
        return ResponseEntity.ok(Map.of("synced", true, "timestamp", Instant.now().toString()));
    }

    @PostMapping("/sync/student/{studentId}")
    public ResponseEntity<Map<String, Object>> syncStudent(@PathVariable UUID studentId) {
        return ResponseEntity.ok(Map.of("synced", true, "student_id", studentId));
    }

    @PostMapping("/export-backup")
    @PreAuthorize("hasAnyRole('SUPREME_ADMIN','HOD')")
    public ResponseEntity<Map<String, Object>> exportBackup() {
        return ResponseEntity.ok(Map.of("exported", true, "timestamp", Instant.now().toString()));
    }

    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> stats() {
        return ResponseEntity.ok(Map.of("total_solved", 0, "active_students", 0));
    }

    @GetMapping("/progress/daily")
    public ResponseEntity<List<Map<String, Object>>> dailyProgress() {
        return ResponseEntity.ok(List.of());
    }

    @GetMapping("/progress/weekly")
    public ResponseEntity<List<Map<String, Object>>> weeklyProgress() {
        return ResponseEntity.ok(List.of());
    }

    @GetMapping("/progress/my")
    public ResponseEntity<Map<String, Object>> myProgress() {
        return ResponseEntity.ok(Map.of("solved", 0, "streak", 0));
    }

    @GetMapping("/progress/student/{studentId}")
    public ResponseEntity<Map<String, Object>> studentProgress(@PathVariable UUID studentId) {
        return ResponseEntity.ok(Map.of("student_id", studentId, "solved", 0));
    }

    @GetMapping({"/export/daily", "/export/weekly", "/export/weekly-detailed", "/export/incomplete"})
    public ResponseEntity<String> exportCsv() {
        return ResponseEntity.ok("register_number,full_name,solved_count\n");
    }
}
