package com.vsbec.itvault.repository;

import com.vsbec.itvault.entity.ProctorEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface ProctorEventRepository extends JpaRepository<ProctorEvent, UUID> {
    List<ProctorEvent> findByAssessmentIdOrderByCreatedAtDesc(UUID assessmentId);
}
