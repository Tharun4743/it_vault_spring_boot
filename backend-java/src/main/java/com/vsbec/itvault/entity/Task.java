package com.vsbec.itvault.entity;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "tasks")
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(length = 100)
    private String category;

    @Column(name = "external_link", length = 1000)
    private String externalLink;

    private Instant deadline;

    @Column(name = "screenshot_instruction", columnDefinition = "TEXT")
    private String screenshotInstruction;

    @Column(name = "custom_field_label")
    private String customFieldLabel;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by", nullable = false)
    private User createdBy;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_id")
    private Department department;

    @Column(length = 50)
    private String status = "OPEN"; // OPEN, COMPLETED, ARCHIVED

    @Column(name = "poster_url", length = 1000)
    private String posterUrl;

    @Column(name = "poster_cloudinary_public_id")
    private String posterCloudinaryPublicId;

    @Column(name = "submission_type", length = 50)
    private String submissionType = "INDIVIDUAL";

    @Column(name = "min_team_size")
    private Integer minTeamSize = 2;

    @Column(name = "max_team_size")
    private Integer maxTeamSize = 5;

    @Column(name = "backed_up_deadline")
    private Instant backedUpDeadline;

    @Column(name = "backup_file_path", length = 1000)
    private String backupFilePath;

    @Column(name = "backup_taken_at")
    private Instant backupTakenAt;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "task_classes",
        joinColumns = @JoinColumn(name = "task_id"),
        inverseJoinColumns = @JoinColumn(name = "class_id")
    )
    private Set<AcademicClass> targetClasses = new HashSet<>();

    @Column(name = "created_at")
    private Instant createdAt = Instant.now();

    @Column(name = "updated_at")
    private Instant updatedAt = Instant.now();

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getExternalLink() { return externalLink; }
    public void setExternalLink(String externalLink) { this.externalLink = externalLink; }
    public Instant getDeadline() { return deadline; }
    public void setDeadline(Instant deadline) { this.deadline = deadline; }
    public String getScreenshotInstruction() { return screenshotInstruction; }
    public void setScreenshotInstruction(String screenshotInstruction) { this.screenshotInstruction = screenshotInstruction; }
    public String getCustomFieldLabel() { return customFieldLabel; }
    public void setCustomFieldLabel(String customFieldLabel) { this.customFieldLabel = customFieldLabel; }
    public User getCreatedBy() { return createdBy; }
    public void setCreatedBy(User createdBy) { this.createdBy = createdBy; }
    public Department getDepartment() { return department; }
    public void setDepartment(Department department) { this.department = department; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getPosterUrl() { return posterUrl; }
    public void setPosterUrl(String posterUrl) { this.posterUrl = posterUrl; }
    public String getPosterCloudinaryPublicId() { return posterCloudinaryPublicId; }
    public void setPosterCloudinaryPublicId(String posterCloudinaryPublicId) { this.posterCloudinaryPublicId = posterCloudinaryPublicId; }
    public String getSubmissionType() { return submissionType; }
    public void setSubmissionType(String submissionType) { this.submissionType = submissionType; }
    public Integer getMinTeamSize() { return minTeamSize; }
    public void setMinTeamSize(Integer minTeamSize) { this.minTeamSize = minTeamSize; }
    public Integer getMaxTeamSize() { return maxTeamSize; }
    public void setMaxTeamSize(Integer maxTeamSize) { this.maxTeamSize = maxTeamSize; }
    public Set<AcademicClass> getTargetClasses() { return targetClasses; }
    public void setTargetClasses(Set<AcademicClass> targetClasses) { this.targetClasses = targetClasses; }
    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Instant updatedAt) { this.updatedAt = updatedAt; }
    public Instant getBackedUpDeadline() { return backedUpDeadline; }
    public void setBackedUpDeadline(Instant backedUpDeadline) { this.backedUpDeadline = backedUpDeadline; }
    public String getBackupFilePath() { return backupFilePath; }
    public void setBackupFilePath(String backupFilePath) { this.backupFilePath = backupFilePath; }
    public Instant getBackupTakenAt() { return backupTakenAt; }
    public void setBackupTakenAt(Instant backupTakenAt) { this.backupTakenAt = backupTakenAt; }
}
