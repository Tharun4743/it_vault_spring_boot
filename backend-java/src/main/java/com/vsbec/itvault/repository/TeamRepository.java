package com.vsbec.itvault.repository;

import com.vsbec.itvault.entity.Team;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface TeamRepository extends JpaRepository<Team, UUID> {
    List<Team> findByTaskId(UUID taskId);
    List<Team> findByLeaderId(UUID leaderId);
}
