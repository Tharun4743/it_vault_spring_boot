package com.vsbec.itvault.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "sync_job_state")
public class SyncJobState {

    @Id
    @Column(name = "job_name", length = 100)
    private String jobName;

    @Column(length = 50)
    private String status = "IDLE";

    @Column(name = "locked_at")
    private Instant lockedAt;

    @Column(name = "lease_until")
    private Instant leaseUntil;

    @Column(name = "last_completed_date", length = 20)
    private String lastCompletedDate;

    @Column(name = "last_processed_index")
    private Integer lastProcessedIndex = 0;

    @Column(columnDefinition = "TEXT")
    private String details = "{}";

    @Column(name = "updated_at")
    private Instant updatedAt = Instant.now();

    public String getJobName() { return jobName; }
    public void setJobName(String jobName) { this.jobName = jobName; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Instant getLockedAt() { return lockedAt; }
    public void setLockedAt(Instant lockedAt) { this.lockedAt = lockedAt; }
    public Instant getLeaseUntil() { return leaseUntil; }
    public void setLeaseUntil(Instant leaseUntil) { this.leaseUntil = leaseUntil; }
    public String getLastCompletedDate() { return lastCompletedDate; }
    public void setLastCompletedDate(String lastCompletedDate) { this.lastCompletedDate = lastCompletedDate; }
    public Integer getLastProcessedIndex() { return lastProcessedIndex == null ? 0 : lastProcessedIndex; }
    public void setLastProcessedIndex(Integer lastProcessedIndex) { this.lastProcessedIndex = lastProcessedIndex; }
    public String getDetails() { return details; }
    public void setDetails(String details) { this.details = details; }
    public Instant getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Instant updatedAt) { this.updatedAt = updatedAt; }
}
