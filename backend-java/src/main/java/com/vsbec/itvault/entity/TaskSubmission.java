package com.vsbec.itvault.entity;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "task_submissions", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"task_id", "user_id"})
})
public class TaskSubmission {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "task_id", nullable = false)
    private Task task;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "custom_field_value", columnDefinition = "TEXT")
    private String customFieldValue;

    @Column(length = 50)
    private String status = "PENDING"; // PENDING, SUBMITTED, COORDINATOR_APPROVED, ADVISOR_APPROVED, VERIFIED, REJECTED

    @Column(name = "screenshot_url", length = 1000)
    private String screenshotUrl;

    @Column(name = "cloudinary_public_id")
    private String cloudinaryPublicId;

    @Column(name = "verification_note", columnDefinition = "TEXT")
    private String verificationNote;

    @Column(name = "rejection_reason", columnDefinition = "TEXT")
    private String rejectionReason;

    @Column(name = "resubmission_count")
    private Integer resubmissionCount = 0;

    @Column(name = "original_filename", length = 500)
    private String originalFilename;

    @Column(name = "not_participating")
    private Boolean notParticipating = false;

    @Column(name = "not_participating_reason", columnDefinition = "TEXT")
    private String notParticipatingReason;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "verified_by_id")
    private User verifiedBy;

    @Column(name = "proof_file_hash", length = 64)
    private String proofFileHash;

    @Column(name = "is_duplicate")
    private Boolean isDuplicate = false;

    @Column(name = "submitted_at")
    private Instant submittedAt;

    @Column(name = "verified_at")
    private Instant verifiedAt;

    @Column(name = "created_at")
    private Instant createdAt = Instant.now();

    @Column(name = "updated_at")
    private Instant updatedAt = Instant.now();

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public Task getTask() { return task; }
    public void setTask(Task task) { this.task = task; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public String getCustomFieldValue() { return customFieldValue; }
    public void setCustomFieldValue(String customFieldValue) { this.customFieldValue = customFieldValue; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getScreenshotUrl() { return screenshotUrl; }
    public void setScreenshotUrl(String screenshotUrl) { this.screenshotUrl = screenshotUrl; }
    public String getCloudinaryPublicId() { return cloudinaryPublicId; }
    public void setCloudinaryPublicId(String cloudinaryPublicId) { this.cloudinaryPublicId = cloudinaryPublicId; }
    public String getVerificationNote() { return verificationNote; }
    public void setVerificationNote(String verificationNote) { this.verificationNote = verificationNote; }
    public String getRejectionReason() { return rejectionReason; }
    public void setRejectionReason(String rejectionReason) { this.rejectionReason = rejectionReason; }
    public Integer getResubmissionCount() { return resubmissionCount == null ? 0 : resubmissionCount; }
    public void setResubmissionCount(Integer resubmissionCount) { this.resubmissionCount = resubmissionCount; }
    public String getOriginalFilename() { return originalFilename; }
    public void setOriginalFilename(String originalFilename) { this.originalFilename = originalFilename; }
    public Boolean getNotParticipating() { return notParticipating != null && notParticipating; }
    public void setNotParticipating(Boolean notParticipating) { this.notParticipating = notParticipating; }
    public String getNotParticipatingReason() { return notParticipatingReason; }
    public void setNotParticipatingReason(String notParticipatingReason) { this.notParticipatingReason = notParticipatingReason; }
    public User getVerifiedBy() { return verifiedBy; }
    public void setVerifiedBy(User verifiedBy) { this.verifiedBy = verifiedBy; }
    public String getProofFileHash() { return proofFileHash; }
    public void setProofFileHash(String proofFileHash) { this.proofFileHash = proofFileHash; }
    public Boolean getIsDuplicate() { return isDuplicate != null && isDuplicate; }
    public void setIsDuplicate(Boolean isDuplicate) { this.isDuplicate = isDuplicate; }
    public Instant getSubmittedAt() { return submittedAt; }
    public void setSubmittedAt(Instant submittedAt) { this.submittedAt = submittedAt; }
    public Instant getVerifiedAt() { return verifiedAt; }
    public void setVerifiedAt(Instant verifiedAt) { this.verifiedAt = verifiedAt; }
    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Instant updatedAt) { this.updatedAt = updatedAt; }
}
