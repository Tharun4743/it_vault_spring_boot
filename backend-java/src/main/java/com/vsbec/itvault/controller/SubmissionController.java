package com.vsbec.itvault.controller;

import com.vsbec.itvault.entity.SubmissionReview;
import com.vsbec.itvault.entity.TaskSubmission;
import com.vsbec.itvault.repository.TaskSubmissionRepository;
import com.vsbec.itvault.service.SubmissionWorkflowService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/submissions")
public class SubmissionController {

    private final TaskSubmissionRepository submissionRepository;
    private final SubmissionWorkflowService workflowService;

    public SubmissionController(TaskSubmissionRepository submissionRepository,
                                SubmissionWorkflowService workflowService) {
        this.submissionRepository = submissionRepository;
        this.workflowService = workflowService;
    }

    public record SubmitRequest(UUID taskId, String screenshotUrl, String cloudinaryPublicId,
                                String originalFilename, String customFieldValue, String proofFileHash) {}

    public record VerifyRequest(String status, String note) {}

    @GetMapping
    public ResponseEntity<List<TaskSubmission>> listSubmissions(
            @RequestParam(required = false) UUID taskId,
            @RequestParam(required = false) String status) {
        if (taskId != null) {
            return ResponseEntity.ok(submissionRepository.findByTaskId(taskId));
        }
        if (status != null) {
            return ResponseEntity.ok(submissionRepository.findByStatus(status));
        }
        return ResponseEntity.ok(submissionRepository.findAll());
    }

    @PostMapping
    public ResponseEntity<TaskSubmission> submit(@RequestBody SubmitRequest request, Authentication auth) {
        UUID studentId = (UUID) auth.getPrincipal();
        TaskSubmission saved = workflowService.submit(
                request.taskId(),
                studentId,
                request.screenshotUrl(),
                request.cloudinaryPublicId(),
                request.originalFilename(),
                request.customFieldValue(),
                request.proofFileHash()
        );
        return ResponseEntity.ok(saved);
    }

    @PatchMapping("/{id}/verify")
    public ResponseEntity<TaskSubmission> verify(@PathVariable UUID id,
                                                 @RequestBody VerifyRequest request,
                                                 Authentication auth) {
        UUID reviewerId = (UUID) auth.getPrincipal();
        TaskSubmission updated = workflowService.review(id, reviewerId, request.status(), request.note());
        return ResponseEntity.ok(updated);
    }

    @GetMapping("/{id}/reviews")
    public ResponseEntity<List<SubmissionReview>> getReviews(@PathVariable UUID id) {
        return ResponseEntity.ok(workflowService.getReviews(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<java.util.Map<String, Object>> deleteSubmission(@PathVariable UUID id) {
        if (!submissionRepository.existsById(id)) {
            throw new com.vsbec.itvault.exception.ResourceNotFoundException("Submission not found");
        }
        submissionRepository.deleteById(id);
        return ResponseEntity.ok(java.util.Map.of("deleted", true));
    }

    public record BatchVerifyRequest(List<UUID> submissionIds, String status, String note) {}

    @PostMapping("/batch-verify")
    public ResponseEntity<java.util.Map<String, Object>> batchVerify(
            @RequestBody BatchVerifyRequest request,
            Authentication auth) {
        UUID reviewerId = (UUID) auth.getPrincipal();
        int updated = 0;
        for (UUID sid : request.submissionIds()) {
            workflowService.review(sid, reviewerId, request.status(), request.note());
            updated++;
        }
        return ResponseEntity.ok(java.util.Map.of("updated", updated));
    }

    public record NotParticipatingRequest(UUID taskId, String reason) {}

    @PostMapping("/not-participating")
    public ResponseEntity<TaskSubmission> markNotParticipating(
            @RequestBody NotParticipatingRequest request,
            Authentication auth) {
        UUID studentId = (UUID) auth.getPrincipal();
        TaskSubmission sub = submissionRepository.findByTaskIdAndUserId(request.taskId(), studentId)
                .orElseThrow(() -> new com.vsbec.itvault.exception.ResourceNotFoundException("Submission not found"));
        sub.setNotParticipating(true);
        sub.setNotParticipatingReason(request.reason());
        sub.setStatus("NOT_PARTICIPATING");
        sub.setUpdatedAt(java.time.Instant.now());
        return ResponseEntity.ok(submissionRepository.save(sub));
    }

    @GetMapping("/screenshot-proxy")
    public ResponseEntity<java.util.Map<String, Object>> screenshotProxy(@RequestParam String url) {
        return ResponseEntity.ok(java.util.Map.of("url", url, "proxied", false));
    }

    @PatchMapping("/{id}/unlock")
    @org.springframework.security.access.prepost.PreAuthorize("hasAnyRole('SUPREME_ADMIN','HOD','CLASS_ADVISOR')")
    public ResponseEntity<TaskSubmission> unlock(@PathVariable UUID id) {
        TaskSubmission sub = submissionRepository.findById(id)
                .orElseThrow(() -> new com.vsbec.itvault.exception.ResourceNotFoundException("Submission not found"));
        sub.setStatus("PENDING");
        sub.setUpdatedAt(java.time.Instant.now());
        return ResponseEntity.ok(submissionRepository.save(sub));
    }
}
