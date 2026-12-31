package com.vsbec.itvault.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/assessment")
public class SkillAssessmentController {

    @GetMapping("/tracks")
    public ResponseEntity<List<String>> tracks() {
        return ResponseEntity.ok(List.of("DSA", "JAVA", "PYTHON", "SQL", "WEB", "CORE_CS"));
    }

    @GetMapping("/questions")
    public ResponseEntity<List<Map<String, Object>>> questions(@RequestParam(required = false) String track) {
        return ResponseEntity.ok(List.of());
    }

    @PostMapping("/questions/bulk")
    @PreAuthorize("hasAnyRole('SUPREME_ADMIN','HOD','CLASS_ADVISOR')")
    public ResponseEntity<Map<String, Object>> bulkQuestions(@RequestBody List<Map<String, Object>> questions) {
        return ResponseEntity.ok(Map.of("imported", questions.size()));
    }

    @PostMapping("/capture-photo")
    public ResponseEntity<Map<String, Object>> capturePhoto(@RequestBody(required = false) Map<String, Object> body) {
        return ResponseEntity.ok(Map.of("captured", true));
    }

    @PostMapping("/submit")
    public ResponseEntity<Map<String, Object>> submit(@RequestBody Map<String, Object> body) {
        return ResponseEntity.ok(Map.of("submitted", true));
    }

    @GetMapping("/my-latest")
    public ResponseEntity<Map<String, Object>> myLatest() {
        return ResponseEntity.ok(Map.of());
    }

    @GetMapping("/my-results")
    public ResponseEntity<List<Map<String, Object>>> myResults() {
        return ResponseEntity.ok(List.of());
    }

    @GetMapping("/remedial-plan")
    public ResponseEntity<Map<String, Object>> remedialPlan() {
        return ResponseEntity.ok(Map.of("items", List.of()));
    }

    @GetMapping("/hod-results")
    @PreAuthorize("hasAnyRole('SUPREME_ADMIN','HOD')")
    public ResponseEntity<List<Map<String, Object>>> hodResults() {
        return ResponseEntity.ok(List.of());
    }

    @GetMapping("/target-preview")
    @PreAuthorize("hasAnyRole('SUPREME_ADMIN','HOD','CLASS_ADVISOR')")
    public ResponseEntity<Map<String, Object>> targetPreview() {
        return ResponseEntity.ok(Map.of("count", 0));
    }

    @PostMapping("/trigger-announcement")
    @PreAuthorize("hasAnyRole('SUPREME_ADMIN','HOD')")
    public ResponseEntity<Map<String, Object>> triggerAnnouncement(@RequestBody(required = false) Map<String, Object> body) {
        return ResponseEntity.ok(Map.of("triggered", true));
    }

    @GetMapping("/assignments")
    public ResponseEntity<List<Map<String, Object>>> assignments() {
        return ResponseEntity.ok(List.of());
    }
}
