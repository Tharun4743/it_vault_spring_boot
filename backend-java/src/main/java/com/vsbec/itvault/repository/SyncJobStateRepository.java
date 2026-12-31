package com.vsbec.itvault.repository;

import com.vsbec.itvault.entity.SyncJobState;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SyncJobStateRepository extends JpaRepository<SyncJobState, String> {
}
