package com.vsbec.itvault.repository;

import com.vsbec.itvault.entity.NotificationPreference;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface NotificationPreferenceRepository extends JpaRepository<NotificationPreference, UUID> {
}
