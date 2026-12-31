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
}
