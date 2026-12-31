package com.vsbec.itvault.controller;

import com.vsbec.itvault.entity.AssessmentQuestion;
import com.vsbec.itvault.entity.AssessmentSubmission;
import com.vsbec.itvault.repository.AssessmentQuestionRepository;
import com.vsbec.itvault.repository.AssessmentSubmissionRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/assessment")
public class SkillAssessmentController {

    private final AssessmentQuestionRepository questionRepository;
    private final AssessmentSubmissionRepository submissionRepository;

    public SkillAssessmentController(AssessmentQuestionRepository questionRepository,
                                     AssessmentSubmissionRepository submissionRepository) {
        this.questionRepository = questionRepository;
        this.submissionRepository = submissionRepository;
    }

    @GetMapping("/tracks")
    public ResponseEntity<List<String>> tracks() {
        return ResponseEntity.ok(List.of("DSA", "JAVA", "PYTHON", "SQL", "WEB", "CORE_CS"));
    }

    @GetMapping("/questions")
    public ResponseEntity<List<AssessmentQuestion>> questions(@RequestParam(required = false) String track) {
        if (track != null && !track.isBlank()) {
            return ResponseEntity.ok(questionRepository.findByTrack(track));
        }
        return ResponseEntity.ok(questionRepository.findAll());
    }

    @PostMapping("/questions/bulk")
    @PreAuthorize("hasAnyRole('SUPREME_ADMIN','HOD','CLASS_ADVISOR')")
    public ResponseEntity<Map<String, Object>> bulkQuestions(@RequestBody List<AssessmentQuestion> questions) {
        List<AssessmentQuestion> saved = questionRepository.saveAll(questions);
        return ResponseEntity.ok(Map.of("imported", saved.size()));
    }

    @PostMapping("/capture-photo")
    public ResponseEntity<Map<String, Object>> capturePhoto(@RequestBody(required = false) Map<String, Object> body) {
        return ResponseEntity.ok(Map.of("captured", true));
    }

    @PostMapping("/submit")
    public ResponseEntity<AssessmentSubmission> submit(@RequestBody AssessmentSubmission submission, Authentication auth) {
        submission.setStudentId((UUID) auth.getPrincipal());
        return ResponseEntity.ok(submissionRepository.save(submission));
    }

    @GetMapping("/my-latest")
    public ResponseEntity<?> myLatest(Authentication auth) {
        var list = submissionRepository.findByStudentIdOrderBySubmittedAtDesc((UUID) auth.getPrincipal());
        return ResponseEntity.ok(list.isEmpty() ? Map.of() : list.get(0));
    }

    @GetMapping("/my-results")
    public ResponseEntity<List<AssessmentSubmission>> myResults(Authentication auth) {
        return ResponseEntity.ok(submissionRepository.findByStudentIdOrderBySubmittedAtDesc((UUID) auth.getPrincipal()));
    }

    @GetMapping("/remedial-plan")
    public ResponseEntity<Map<String, Object>> remedialPlan(Authentication auth) {
        var list = submissionRepository.findByStudentIdOrderBySubmittedAtDesc((UUID) auth.getPrincipal());
        return ResponseEntity.ok(Map.of("items", list));
    }

    @GetMapping("/hod-results")
    @PreAuthorize("hasAnyRole('SUPREME_ADMIN','HOD')")
    public ResponseEntity<List<AssessmentSubmission>> hodResults() {
        return ResponseEntity.ok(submissionRepository.findAllByOrderBySubmittedAtDesc());
    }

    @GetMapping("/target-preview")
    @PreAuthorize("hasAnyRole('SUPREME_ADMIN','HOD','CLASS_ADVISOR')")
    public ResponseEntity<Map<String, Object>> targetPreview() {
        return ResponseEntity.ok(Map.of("count", questionRepository.count()));
    }

    @PostMapping("/trigger-announcement")
    @PreAuthorize("hasAnyRole('SUPREME_ADMIN','HOD')")
    public ResponseEntity<Map<String, Object>> triggerAnnouncement(@RequestBody(required = false) Map<String, Object> body) {
        return ResponseEntity.ok(Map.of("triggered", true));
    }

    @GetMapping("/assignments")
    public ResponseEntity<List<AssessmentQuestion>> assignments() {
        return ResponseEntity.ok(questionRepository.findAll());
    }
}
