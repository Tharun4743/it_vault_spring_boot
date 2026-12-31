package com.vsbec.itvault.entity;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "coding_targets")
public class CodingTarget {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, length = 20)
    private String platform; // LEETCODE, GITHUB

    @Column(nullable = false)
    private String title;

    @Column(name = "target_count")
    private Integer targetCount = 0;

    @Column(name = "due_date")
    private String dueDate;

    @Column(name = "created_at")
    private Instant createdAt = Instant.now();

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public String getPlatform() { return platform; }
    public void setPlatform(String platform) { this.platform = platform; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public Integer getTargetCount() { return targetCount == null ? 0 : targetCount; }
    public void setTargetCount(Integer targetCount) { this.targetCount = targetCount; }
    public String getDueDate() { return dueDate; }
    public void setDueDate(String dueDate) { this.dueDate = dueDate; }
    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
