package com.vsbec.itvault.repository;

import com.vsbec.itvault.entity.CodingTarget;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface CodingTargetRepository extends JpaRepository<CodingTarget, UUID> {
    List<CodingTarget> findByPlatformOrderByCreatedAtDesc(String platform);
}
