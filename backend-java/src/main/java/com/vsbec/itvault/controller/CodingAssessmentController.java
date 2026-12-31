package com.vsbec.itvault.controller;

import com.vsbec.itvault.entity.CodingAssessment;
import com.vsbec.itvault.exception.ResourceNotFoundException;
import com.vsbec.itvault.repository.CodingAssessmentRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api")
public class CodingAssessmentController {

    private final CodingAssessmentRepository assessmentRepository;

    public CodingAssessmentController(CodingAssessmentRepository assessmentRepository) {
        this.assessmentRepository = assessmentRepository;
    }

    @GetMapping("/student/coding-assessments")
    public ResponseEntity<List<CodingAssessment>> listPublished() {
        return ResponseEntity.ok(assessmentRepository.findByStatusOrderByCreatedAtDesc("PUBLISHED"));
    }

    @GetMapping("/industry/coding-assessments")
    @PreAuthorize("hasAnyRole('INDUSTRY','INDUSTRY_HR','HR','SUPREME_ADMIN','HOD')")
    public ResponseEntity<List<CodingAssessment>> listMine(Authentication auth) {
        return ResponseEntity.ok(assessmentRepository.findByCreatedByOrderByCreatedAtDesc((UUID) auth.getPrincipal()));
    }

    @PostMapping("/industry/coding-assessments")
    @PreAuthorize("hasAnyRole('INDUSTRY','INDUSTRY_HR','HR','SUPREME_ADMIN','HOD')")
    public ResponseEntity<CodingAssessment> create(@RequestBody CodingAssessment assessment, Authentication auth) {
        assessment.setCreatedBy((UUID) auth.getPrincipal());
        assessment.setStatus("DRAFT");
        assessment.setCreatedAt(Instant.now());
        return ResponseEntity.ok(assessmentRepository.save(assessment));
    }

    @RequestMapping(value = "/industry/coding-assessments/{id}/publish",
            method = {RequestMethod.PUT, RequestMethod.POST})
    @PreAuthorize("hasAnyRole('INDUSTRY','INDUSTRY_HR','HR','SUPREME_ADMIN','HOD')")
    public ResponseEntity<CodingAssessment> publish(@PathVariable UUID id) {
        CodingAssessment assessment = assessmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Assessment not found"));
        assessment.setStatus("PUBLISHED");
        return ResponseEntity.ok(assessmentRepository.save(assessment));
    }

    @GetMapping("/industry/coding-assessments/{id}")
    @PreAuthorize("hasAnyRole('INDUSTRY','INDUSTRY_HR','HR','SUPREME_ADMIN','HOD')")
    public ResponseEntity<CodingAssessment> getOne(@PathVariable UUID id) {
        return ResponseEntity.ok(assessmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Assessment not found")));
    }

    @GetMapping("/industry/coding-assessments/{id}/questions")
    @PreAuthorize("hasAnyRole('INDUSTRY','INDUSTRY_HR','HR','SUPREME_ADMIN','HOD')")
    public ResponseEntity<List<java.util.Map<String, Object>>> listQuestions(@PathVariable UUID id) {
        return ResponseEntity.ok(List.of());
    }

    @PostMapping("/industry/coding-assessments/{id}/questions")
    @PreAuthorize("hasAnyRole('INDUSTRY','INDUSTRY_HR','HR','SUPREME_ADMIN','HOD')")
    public ResponseEntity<java.util.Map<String, Object>> addQuestion(@PathVariable UUID id, @RequestBody java.util.Map<String, Object> body) {
        return ResponseEntity.ok(java.util.Map.of("created", true, "assessment_id", id));
    }

    @PutMapping("/industry/coding-assessments/{id}/questions/{questionId}")
    @PreAuthorize("hasAnyRole('INDUSTRY','INDUSTRY_HR','HR','SUPREME_ADMIN','HOD')")
    public ResponseEntity<java.util.Map<String, Object>> updateQuestion(@PathVariable UUID id, @PathVariable UUID questionId, @RequestBody java.util.Map<String, Object> body) {
        return ResponseEntity.ok(java.util.Map.of("updated", true, "question_id", questionId));
    }

    @DeleteMapping("/industry/coding-assessments/{id}/questions/{questionId}")
    @PreAuthorize("hasAnyRole('INDUSTRY','INDUSTRY_HR','HR','SUPREME_ADMIN','HOD')")
    public ResponseEntity<java.util.Map<String, Object>> deleteQuestion(@PathVariable UUID id, @PathVariable UUID questionId) {
        return ResponseEntity.ok(java.util.Map.of("deleted", true, "question_id", questionId));
    }

    @GetMapping("/industry/coding-assessments/{id}/results")
    @PreAuthorize("hasAnyRole('INDUSTRY','INDUSTRY_HR','HR','SUPREME_ADMIN','HOD')")
    public ResponseEntity<List<java.util.Map<String, Object>>> results(@PathVariable UUID id) {
        return ResponseEntity.ok(List.of());
    }

    @PostMapping("/student/coding-assessments/{id}/start")
    public ResponseEntity<java.util.Map<String, Object>> start(@PathVariable UUID id) {
        return ResponseEntity.ok(java.util.Map.of("started", true, "assessment_id", id));
    }

    @GetMapping("/student/coding-assessments/{id}/attempt")
    public ResponseEntity<java.util.Map<String, Object>> attempt(@PathVariable UUID id) {
        return ResponseEntity.ok(java.util.Map.of("assessment_id", id, "status", "IN_PROGRESS"));
    }

    @PostMapping("/student/coding-assessments/draft")
    public ResponseEntity<java.util.Map<String, Object>> saveDraft(@RequestBody java.util.Map<String, Object> body) {
        return ResponseEntity.ok(java.util.Map.of("saved", true));
    }

    @PostMapping("/student/coding-assessments/run")
    public ResponseEntity<java.util.Map<String, Object>> runCode(@RequestBody java.util.Map<String, Object> body) {
        return ResponseEntity.ok(java.util.Map.of("executed", true));
    }

    @PostMapping("/student/coding-assessments/submit")
    public ResponseEntity<java.util.Map<String, Object>> submitCode(@RequestBody java.util.Map<String, Object> body) {
        return ResponseEntity.ok(java.util.Map.of("submitted", true));
    }

    @PostMapping("/student/coding-assessments/{id}/finish")
    public ResponseEntity<java.util.Map<String, Object>> finish(@PathVariable UUID id) {
        return ResponseEntity.ok(java.util.Map.of("finished", true, "assessment_id", id));
    }

    @PostMapping("/student/coding-assessments/proctor-event")
    public ResponseEntity<java.util.Map<String, Object>> proctorEvent(@RequestBody java.util.Map<String, Object> body) {
        return ResponseEntity.ok(java.util.Map.of("recorded", true));
    }
}
