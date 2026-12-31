package com.vsbec.itvault.repository;

import com.vsbec.itvault.entity.TeamInvitation;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface TeamInvitationRepository extends JpaRepository<TeamInvitation, UUID> {
    List<TeamInvitation> findByInviteeIdAndStatus(UUID inviteeId, String status);
    List<TeamInvitation> findByTeamId(UUID teamId);
}
