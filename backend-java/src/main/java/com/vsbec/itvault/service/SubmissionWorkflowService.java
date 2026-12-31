package com.vsbec.itvault.service;

import com.vsbec.itvault.entity.SubmissionReview;
import com.vsbec.itvault.entity.Task;
import com.vsbec.itvault.entity.TaskSubmission;
import com.vsbec.itvault.entity.User;
import com.vsbec.itvault.exception.BadRequestException;
import com.vsbec.itvault.exception.ResourceNotFoundException;
import com.vsbec.itvault.repository.SubmissionReviewRepository;
import com.vsbec.itvault.repository.TaskRepository;
import com.vsbec.itvault.repository.TaskSubmissionRepository;
import com.vsbec.itvault.repository.UserRepository;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

/**
 * Enforces the strict approval workflow:
 * Student (SUBMITTED) -> Student Coordinator (COORDINATOR_APPROVED) -> Class Advisor (ADVISOR_APPROVED) -> HOD (VERIFIED)
 * Any reviewer may reject a submission, capturing a snapshot in submission_reviews.
 */
@Service
public class SubmissionWorkflowService {

    private final TaskSubmissionRepository submissionRepository;
    private final SubmissionReviewRepository reviewRepository;
    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    public SubmissionWorkflowService(TaskSubmissionRepository submissionRepository,
                                     SubmissionReviewRepository reviewRepository,
                                     TaskRepository taskRepository,
                                     UserRepository userRepository) {
        this.submissionRepository = submissionRepository;
        this.reviewRepository = reviewRepository;
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public TaskSubmission submit(UUID taskId, UUID studentId, String screenshotUrl,
                                 String cloudinaryPublicId, String originalFilename,
                                 String customFieldValue, String proofFileHash) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found"));
        User student = userRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));

        if (!"OPEN".equalsIgnoreCase(task.getStatus())) {
            throw new BadRequestException("Task is not open for submissions");
        }

        TaskSubmission submission = submissionRepository.findByTaskIdAndUserId(taskId, studentId)
                .orElseGet(TaskSubmission::new);

        boolean isResubmission = submission.getId() != null && "REJECTED".equalsIgnoreCase(submission.getStatus());
        if (isResubmission) {
            submission.setResubmissionCount(submission.getResubmissionCount() + 1);
        }

        boolean isDuplicate = false;
        if (proofFileHash != null && !proofFileHash.isBlank()) {
            isDuplicate = submissionRepository.findFirstByProofFileHashAndTaskId(proofFileHash, taskId)
                    .filter(existing -> !existing.getUser().getId().equals(studentId))
                    .isPresent();
        }

        submission.setTask(task);
        submission.setUser(student);
        submission.setScreenshotUrl(screenshotUrl);
        submission.setCloudinaryPublicId(cloudinaryPublicId);
        submission.setOriginalFilename(originalFilename);
        submission.setCustomFieldValue(customFieldValue);
        submission.setProofFileHash(proofFileHash);
        submission.setIsDuplicate(isDuplicate);
        submission.setNotParticipating(false);
        submission.setRejectionReason(null);
        submission.setStatus("SUBMITTED");
        submission.setSubmittedAt(Instant.now());
        submission.setUpdatedAt(Instant.now());

        return submissionRepository.save(submission);
    }

    @Transactional
    public TaskSubmission review(UUID submissionId, UUID reviewerId, String targetStatus, String note) {
        TaskSubmission submission = submissionRepository.findById(submissionId)
                .orElseThrow(() -> new ResourceNotFoundException("Submission not found"));
        User reviewer = userRepository.findById(reviewerId)
                .orElseThrow(() -> new ResourceNotFoundException("Reviewer not found"));

        String previousStatus = submission.getStatus();
        String normalizedTarget = targetStatus == null ? "" : targetStatus.toUpperCase();

        if ("REJECTED".equals(normalizedTarget)) {
            if (!canReview(reviewer)) {
                throw new AccessDeniedException("Only Coordinator, Advisor, HOD, or Admin can reject submissions");
            }
            if (note == null || note.isBlank()) {
                throw new BadRequestException("Rejection reason is required");
            }
            saveReviewSnapshot(submission, reviewer, previousStatus, "REJECTED", note);
            submission.setStatus("REJECTED");
            submission.setRejectionReason(note);
            submission.setVerifiedBy(reviewer);
            submission.setVerifiedAt(Instant.now());
            submission.setUpdatedAt(Instant.now());
            return submissionRepository.save(submission);
        }

        // Strict progression: SUBMITTED -> COORDINATOR_APPROVED -> ADVISOR_APPROVED -> VERIFIED
        if ("COORDINATOR_APPROVED".equals(normalizedTarget)) {
            if (!reviewer.getIsCoordinator() && !"SUPREME_ADMIN".equals(reviewer.getRole())) {
                throw new AccessDeniedException("Only a Student Coordinator can perform coordinator approval");
            }
            if (!"SUBMITTED".equals(previousStatus)) {
                throw new BadRequestException("Submission must be in SUBMITTED state for coordinator approval");
            }
        } else if ("ADVISOR_APPROVED".equals(normalizedTarget)) {
            if (!"CLASS_ADVISOR".equals(reviewer.getRole()) && !"SUPREME_ADMIN".equals(reviewer.getRole())) {
                throw new AccessDeniedException("Only a Class Advisor can perform advisor approval");
            }
            if (!"COORDINATOR_APPROVED".equals(previousStatus) && !"SUBMITTED".equals(previousStatus)) {
                throw new BadRequestException("Submission must be approved by Coordinator before Advisor approval");
            }
        } else if ("VERIFIED".equals(normalizedTarget)) {
            if (!"HOD".equals(reviewer.getRole()) && !"SUPREME_ADMIN".equals(reviewer.getRole())) {
                throw new AccessDeniedException("Only HOD or Supreme Admin can perform final verification");
            }
            if (!"ADVISOR_APPROVED".equals(previousStatus) && !"SUPREME_ADMIN".equals(reviewer.getRole())) {
                throw new BadRequestException("Submission must complete Advisor approval before final HOD verification");
            }
        } else {
            throw new BadRequestException("Unsupported target status: " + targetStatus);
        }

        saveReviewSnapshot(submission, reviewer, previousStatus, normalizedTarget, note);
        submission.setStatus(normalizedTarget);
        submission.setVerificationNote(note);
        submission.setVerifiedBy(reviewer);
        submission.setVerifiedAt(Instant.now());
        submission.setUpdatedAt(Instant.now());
        return submissionRepository.save(submission);
    }

    public List<SubmissionReview> getReviews(UUID submissionId) {
        return reviewRepository.findBySubmissionIdOrderByCreatedAtDesc(submissionId);
    }

    private boolean canReview(User user) {
        return user.getIsCoordinator()
                || "CLASS_ADVISOR".equals(user.getRole())
                || "HOD".equals(user.getRole())
                || "SUPREME_ADMIN".equals(user.getRole());
    }

    private void saveReviewSnapshot(TaskSubmission submission, User reviewer,
                                    String previousStatus, String newStatus, String feedback) {
        SubmissionReview review = new SubmissionReview();
        review.setSubmission(submission);
        review.setReviewer(reviewer);
        review.setPreviousStatus(previousStatus);
        review.setNewStatus(newStatus);
        review.setFeedback(feedback);
        review.setSnapshotScreenshotUrl(submission.getScreenshotUrl());
        review.setSnapshotCloudinaryPublicId(submission.getCloudinaryPublicId());
        review.setSnapshotOriginalFilename(submission.getOriginalFilename());
        review.setSnapshotCustomFieldValue(submission.getCustomFieldValue());
        review.setSnapshotSubmittedAt(submission.getSubmittedAt());
        reviewRepository.save(review);
    }
}
