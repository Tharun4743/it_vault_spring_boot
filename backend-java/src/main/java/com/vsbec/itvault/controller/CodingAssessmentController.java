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
    private final com.vsbec.itvault.repository.CodingQuestionRepository questionRepository;
    private final com.vsbec.itvault.repository.CodingAttemptRepository attemptRepository;
    private final com.vsbec.itvault.repository.ProctorEventRepository proctorEventRepository;

    public CodingAssessmentController(CodingAssessmentRepository assessmentRepository,
                                      com.vsbec.itvault.repository.CodingQuestionRepository questionRepository,
                                      com.vsbec.itvault.repository.CodingAttemptRepository attemptRepository,
                                      com.vsbec.itvault.repository.ProctorEventRepository proctorEventRepository) {
        this.assessmentRepository = assessmentRepository;
        this.questionRepository = questionRepository;
        this.attemptRepository = attemptRepository;
        this.proctorEventRepository = proctorEventRepository;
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
    public ResponseEntity<List<com.vsbec.itvault.entity.CodingQuestion>> listQuestions(@PathVariable UUID id) {
        return ResponseEntity.ok(questionRepository.findByAssessmentIdOrderByCreatedAtAsc(id));
    }

    @PostMapping("/industry/coding-assessments/{id}/questions")
    @PreAuthorize("hasAnyRole('INDUSTRY','INDUSTRY_HR','HR','SUPREME_ADMIN','HOD')")
    public ResponseEntity<com.vsbec.itvault.entity.CodingQuestion> addQuestion(@PathVariable UUID id, @RequestBody com.vsbec.itvault.entity.CodingQuestion question) {
        question.setAssessmentId(id);
        return ResponseEntity.ok(questionRepository.save(question));
    }

    @PutMapping("/industry/coding-assessments/{id}/questions/{questionId}")
    @PreAuthorize("hasAnyRole('INDUSTRY','INDUSTRY_HR','HR','SUPREME_ADMIN','HOD')")
    public ResponseEntity<com.vsbec.itvault.entity.CodingQuestion> updateQuestion(@PathVariable UUID id, @PathVariable UUID questionId, @RequestBody com.vsbec.itvault.entity.CodingQuestion body) {
        var existing = questionRepository.findById(questionId)
                .orElseThrow(() -> new ResourceNotFoundException("Question not found"));
        if (body.getTitle() != null) existing.setTitle(body.getTitle());
        if (body.getDescription() != null) existing.setDescription(body.getDescription());
        if (body.getDifficulty() != null) existing.setDifficulty(body.getDifficulty());
        if (body.getStarterCode() != null) existing.setStarterCode(body.getStarterCode());
        return ResponseEntity.ok(questionRepository.save(existing));
    }

    @DeleteMapping("/industry/coding-assessments/{id}/questions/{questionId}")
    @PreAuthorize("hasAnyRole('INDUSTRY','INDUSTRY_HR','HR','SUPREME_ADMIN','HOD')")
    public ResponseEntity<java.util.Map<String, Object>> deleteQuestion(@PathVariable UUID id, @PathVariable UUID questionId) {
        if (!questionRepository.existsById(questionId)) {
            throw new ResourceNotFoundException("Question not found");
        }
        questionRepository.deleteById(questionId);
        return ResponseEntity.ok(java.util.Map.of("deleted", true, "question_id", questionId));
    }

    @GetMapping("/industry/coding-assessments/{id}/results")
    @PreAuthorize("hasAnyRole('INDUSTRY','INDUSTRY_HR','HR','SUPREME_ADMIN','HOD')")
    public ResponseEntity<List<com.vsbec.itvault.entity.CodingAttempt>> results(@PathVariable UUID id) {
        return ResponseEntity.ok(attemptRepository.findByAssessmentIdOrderByStartedAtDesc(id));
    }

    @PostMapping("/student/coding-assessments/{id}/start")
    public ResponseEntity<com.vsbec.itvault.entity.CodingAttempt> start(@PathVariable UUID id, Authentication auth) {
        UUID studentId = (UUID) auth.getPrincipal();
        var attempt = attemptRepository.findByAssessmentIdAndStudentId(id, studentId).orElseGet(() -> {
            var a = new com.vsbec.itvault.entity.CodingAttempt();
            a.setAssessmentId(id);
            a.setStudentId(studentId);
            a.setStatus("IN_PROGRESS");
            return attemptRepository.save(a);
        });
        return ResponseEntity.ok(attempt);
    }

    @GetMapping("/student/coding-assessments/{id}/attempt")
    public ResponseEntity<com.vsbec.itvault.entity.CodingAttempt> attempt(@PathVariable UUID id, Authentication auth) {
        UUID studentId = (UUID) auth.getPrincipal();
        return ResponseEntity.ok(attemptRepository.findByAssessmentIdAndStudentId(id, studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Attempt not found")));
    }

    @PostMapping("/student/coding-assessments/draft")
    public ResponseEntity<com.vsbec.itvault.entity.CodingAttempt> saveDraft(@RequestBody java.util.Map<String, String> body, Authentication auth) {
        UUID assessmentId = UUID.fromString(body.get("assessment_id"));
        UUID studentId = (UUID) auth.getPrincipal();
        var attempt = attemptRepository.findByAssessmentIdAndStudentId(assessmentId, studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Attempt not found"));
        attempt.setDraftCode(body.get("code"));
        return ResponseEntity.ok(attemptRepository.save(attempt));
    }

    @PostMapping("/student/coding-assessments/{id}/finish")
    public ResponseEntity<com.vsbec.itvault.entity.CodingAttempt> finish(@PathVariable UUID id, Authentication auth) {
        UUID studentId = (UUID) auth.getPrincipal();
        var attempt = attemptRepository.findByAssessmentIdAndStudentId(id, studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Attempt not found"));
        attempt.setStatus("SUBMITTED");
        attempt.setFinishedAt(Instant.now());
        return ResponseEntity.ok(attemptRepository.save(attempt));
    }

    @PostMapping("/student/coding-assessments/proctor-event")
    public ResponseEntity<com.vsbec.itvault.entity.ProctorEvent> proctorEvent(@RequestBody java.util.Map<String, String> body, Authentication auth) {
        var event = new com.vsbec.itvault.entity.ProctorEvent();
        event.setStudentId((UUID) auth.getPrincipal());
        if (body.get("assessment_id") != null && !body.get("assessment_id").isBlank()) {
            event.setAssessmentId(UUID.fromString(body.get("assessment_id")));
        }
        event.setEventType(body.getOrDefault("event_type", "UNKNOWN"));
        event.setDetails(body.get("details"));
        return ResponseEntity.ok(proctorEventRepository.save(event));
    }
}
