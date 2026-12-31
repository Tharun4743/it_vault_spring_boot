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
}
