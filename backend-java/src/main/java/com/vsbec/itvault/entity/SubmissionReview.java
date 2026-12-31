package com.vsbec.itvault.entity;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "submission_reviews")
public class SubmissionReview {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "submission_id", nullable = false)
    private TaskSubmission submission;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reviewer_id", nullable = false)
    private User reviewer;

    @Column(name = "previous_status", length = 50)
    private String previousStatus;

    @Column(name = "new_status", nullable = false, length = 50)
    private String newStatus;

    @Column(columnDefinition = "TEXT")
    private String feedback;

    @Column(name = "snapshot_screenshot_url", length = 1000)
    private String snapshotScreenshotUrl;

    @Column(name = "snapshot_cloudinary_public_id")
    private String snapshotCloudinaryPublicId;

    @Column(name = "snapshot_original_filename", length = 500)
    private String snapshotOriginalFilename;

    @Column(name = "snapshot_custom_field_value", columnDefinition = "TEXT")
    private String snapshotCustomFieldValue;

    @Column(name = "snapshot_submitted_at")
    private Instant snapshotSubmittedAt;

    @Column(name = "created_at")
    private Instant createdAt = Instant.now();

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public TaskSubmission getSubmission() { return submission; }
    public void setSubmission(TaskSubmission submission) { this.submission = submission; }
    public User getReviewer() { return reviewer; }
    public void setReviewer(User reviewer) { this.reviewer = reviewer; }
    public String getPreviousStatus() { return previousStatus; }
    public void setPreviousStatus(String previousStatus) { this.previousStatus = previousStatus; }
    public String getNewStatus() { return newStatus; }
    public void setNewStatus(String newStatus) { this.newStatus = newStatus; }
    public String getFeedback() { return feedback; }
    public void setFeedback(String feedback) { this.feedback = feedback; }
    public String getSnapshotScreenshotUrl() { return snapshotScreenshotUrl; }
    public void setSnapshotScreenshotUrl(String snapshotScreenshotUrl) { this.snapshotScreenshotUrl = snapshotScreenshotUrl; }
    public String getSnapshotCloudinaryPublicId() { return snapshotCloudinaryPublicId; }
    public void setSnapshotCloudinaryPublicId(String snapshotCloudinaryPublicId) { this.snapshotCloudinaryPublicId = snapshotCloudinaryPublicId; }
    public String getSnapshotOriginalFilename() { return snapshotOriginalFilename; }
    public void setSnapshotOriginalFilename(String snapshotOriginalFilename) { this.snapshotOriginalFilename = snapshotOriginalFilename; }
    public String getSnapshotCustomFieldValue() { return snapshotCustomFieldValue; }
    public void setSnapshotCustomFieldValue(String snapshotCustomFieldValue) { this.snapshotCustomFieldValue = snapshotCustomFieldValue; }
    public Instant getSnapshotSubmittedAt() { return snapshotSubmittedAt; }
    public void setSnapshotSubmittedAt(Instant snapshotSubmittedAt) { this.snapshotSubmittedAt = snapshotSubmittedAt; }
    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
