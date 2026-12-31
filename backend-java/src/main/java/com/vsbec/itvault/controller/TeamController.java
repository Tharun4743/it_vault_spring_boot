package com.vsbec.itvault.controller;

import com.vsbec.itvault.entity.Team;
import com.vsbec.itvault.entity.TeamInvitation;
import com.vsbec.itvault.entity.TeamMember;
import com.vsbec.itvault.exception.BadRequestException;
import com.vsbec.itvault.exception.ResourceNotFoundException;
import com.vsbec.itvault.repository.TeamInvitationRepository;
import com.vsbec.itvault.repository.TeamMemberRepository;
import com.vsbec.itvault.repository.TeamRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/team")
public class TeamController {

    private final TeamRepository teamRepository;
    private final TeamMemberRepository memberRepository;
    private final TeamInvitationRepository invitationRepository;

    public TeamController(TeamRepository teamRepository,
                          TeamMemberRepository memberRepository,
                          TeamInvitationRepository invitationRepository) {
        this.teamRepository = teamRepository;
        this.memberRepository = memberRepository;
        this.invitationRepository = invitationRepository;
    }

    @GetMapping("/my")
    public ResponseEntity<List<Team>> myTeams(Authentication auth) {
        UUID userId = (UUID) auth.getPrincipal();
        return ResponseEntity.ok(teamRepository.findByLeaderId(userId));
    }

    @GetMapping("/task/{taskId}")
    public ResponseEntity<List<Team>> teamsByTask(@PathVariable UUID taskId) {
        return ResponseEntity.ok(teamRepository.findByTaskId(taskId));
    }

    @PostMapping("/create")
    @Transactional
    public ResponseEntity<Team> create(@RequestBody Team team, Authentication auth) {
        UUID leaderId = (UUID) auth.getPrincipal();
        team.setLeaderId(leaderId);
        team.setStatus("FORMING");
        team.setCreatedAt(Instant.now());
        Team saved = teamRepository.save(team);

        TeamMember leader = new TeamMember();
        leader.setTeamId(saved.getId());
        leader.setUserId(leaderId);
        leader.setRole("LEADER");
        memberRepository.save(leader);

        return ResponseEntity.ok(saved);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> delete(@PathVariable UUID id) {
        if (!teamRepository.existsById(id)) {
            throw new ResourceNotFoundException("Team not found");
        }
        teamRepository.deleteById(id);
        return ResponseEntity.ok(Map.of("deleted", true));
    }

    @GetMapping("/classmates/{taskId}")
    public ResponseEntity<List<Team>> classmates(@PathVariable UUID taskId) {
        return ResponseEntity.ok(teamRepository.findByTaskId(taskId));
    }

    @PostMapping("/invite")
    public ResponseEntity<TeamInvitation> invite(@RequestBody Map<String, String> body, Authentication auth) {
        UUID teamId = UUID.fromString(body.get("team_id"));
        UUID inviteeId = UUID.fromString(body.get("invitee_id"));
        if (!teamRepository.existsById(teamId)) {
            throw new ResourceNotFoundException("Team not found");
        }
        TeamInvitation inv = new TeamInvitation();
        inv.setTeamId(teamId);
        inv.setInviterId((UUID) auth.getPrincipal());
        inv.setInviteeId(inviteeId);
        inv.setStatus("PENDING");
        return ResponseEntity.ok(invitationRepository.save(inv));
    }

    @PostMapping("/respond")
    @Transactional
    public ResponseEntity<Map<String, Object>> respond(@RequestBody Map<String, String> body, Authentication auth) {
        UUID invitationId = UUID.fromString(body.get("invitation_id"));
        String action = body.getOrDefault("action", "").toUpperCase();
        TeamInvitation inv = invitationRepository.findById(invitationId)
                .orElseThrow(() -> new ResourceNotFoundException("Invitation not found"));
        if (!"ACCEPT".equals(action) && !"DECLINE".equals(action)) {
            throw new BadRequestException("action must be ACCEPT or DECLINE");
        }
        inv.setStatus("ACCEPT".equals(action) ? "ACCEPTED" : "DECLINED");
        invitationRepository.save(inv);

        if ("ACCEPT".equals(action)) {
            UUID userId = (UUID) auth.getPrincipal();
            memberRepository.findByTeamIdAndUserId(inv.getTeamId(), userId).orElseGet(() -> {
                TeamMember m = new TeamMember();
                m.setTeamId(inv.getTeamId());
                m.setUserId(userId);
                m.setRole("MEMBER");
                return memberRepository.save(m);
            });
        }
        return ResponseEntity.ok(Map.of("status", inv.getStatus()));
    }

    @PostMapping("/leave")
    public ResponseEntity<Map<String, Object>> leave(@RequestBody Map<String, String> body, Authentication auth) {
        UUID teamId = UUID.fromString(body.get("team_id"));
        UUID userId = (UUID) auth.getPrincipal();
        memberRepository.findByTeamIdAndUserId(teamId, userId).ifPresent(memberRepository::delete);
        return ResponseEntity.ok(Map.of("left", true));
    }

    @DeleteMapping("/member/{id}")
    public ResponseEntity<Map<String, Object>> removeMember(@PathVariable UUID id) {
        if (!memberRepository.existsById(id)) {
            throw new ResourceNotFoundException("Team member not found");
        }
        memberRepository.deleteById(id);
        return ResponseEntity.ok(Map.of("removed", true, "id", id));
    }

    @GetMapping("/submissions")
    public ResponseEntity<List<Team>> teamSubmissions() {
        return ResponseEntity.ok(teamRepository.findAll());
    }

    @PostMapping("/review")
    public ResponseEntity<Map<String, Object>> reviewTeam(@RequestBody Map<String, String> body) {
        UUID teamId = UUID.fromString(body.get("team_id"));
        Team team = teamRepository.findById(teamId)
                .orElseThrow(() -> new ResourceNotFoundException("Team not found"));
        team.setStatus(body.getOrDefault("status", team.getStatus()));
        teamRepository.save(team);
        return ResponseEntity.ok(Map.of("reviewed", true, "status", team.getStatus()));
    }

    @GetMapping("/report")
    public ResponseEntity<Map<String, Object>> teamReport() {
        return ResponseEntity.ok(Map.of(
                "total_teams", teamRepository.count(),
                "total_members", memberRepository.count(),
                "pending_invitations", invitationRepository.count()
        ));
    }
}
