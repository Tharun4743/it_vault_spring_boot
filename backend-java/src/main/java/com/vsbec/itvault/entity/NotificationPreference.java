package com.vsbec.itvault.entity;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "notification_preferences")
public class NotificationPreference {

    @Id
    @Column(name = "user_id")
    private UUID userId;

    private Boolean email = true;
    private Boolean telegram = true;
    private Boolean push = true;

    @Column(name = "updated_at")
    private Instant updatedAt = Instant.now();

    public UUID getUserId() { return userId; }
    public void setUserId(UUID userId) { this.userId = userId; }
    public Boolean getEmail() { return email != null && email; }
    public void setEmail(Boolean email) { this.email = email; }
    public Boolean getTelegram() { return telegram != null && telegram; }
    public void setTelegram(Boolean telegram) { this.telegram = telegram; }
    public Boolean getPush() { return push != null && push; }
    public void setPush(Boolean push) { this.push = push; }
    public Instant getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Instant updatedAt) { this.updatedAt = updatedAt; }
}
