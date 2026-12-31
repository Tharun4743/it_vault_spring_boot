package com.vsbec.itvault.controller;

import com.vsbec.itvault.entity.Team;
import com.vsbec.itvault.exception.ResourceNotFoundException;
import com.vsbec.itvault.repository.TeamRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/team")
public class TeamController {

    private final TeamRepository teamRepository;

    public TeamController(TeamRepository teamRepository) {
        this.teamRepository = teamRepository;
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
    public ResponseEntity<Team> create(@RequestBody Team team, Authentication auth) {
        team.setLeaderId((UUID) auth.getPrincipal());
        team.setStatus("FORMING");
        team.setCreatedAt(Instant.now());
        return ResponseEntity.ok(teamRepository.save(team));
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
    public ResponseEntity<List<Map<String, Object>>> classmates(@PathVariable UUID taskId) {
        return ResponseEntity.ok(List.of());
    }

    @PostMapping("/invite")
    public ResponseEntity<Map<String, Object>> invite(@RequestBody Map<String, Object> body) {
        return ResponseEntity.ok(Map.of("invited", true));
    }

    @PostMapping("/respond")
    public ResponseEntity<Map<String, Object>> respond(@RequestBody Map<String, Object> body) {
        return ResponseEntity.ok(Map.of("updated", true));
    }

    @PostMapping("/leave")
    public ResponseEntity<Map<String, Object>> leave(@RequestBody Map<String, Object> body) {
        return ResponseEntity.ok(Map.of("left", true));
    }

    @DeleteMapping("/member/{id}")
    public ResponseEntity<Map<String, Object>> removeMember(@PathVariable UUID id) {
        return ResponseEntity.ok(Map.of("removed", true, "id", id));
    }

    @GetMapping("/submissions")
    public ResponseEntity<List<Map<String, Object>>> teamSubmissions() {
        return ResponseEntity.ok(List.of());
    }

    @PostMapping("/review")
    public ResponseEntity<Map<String, Object>> reviewTeam(@RequestBody Map<String, Object> body) {
        return ResponseEntity.ok(Map.of("reviewed", true));
    }

    @GetMapping("/report")
    public ResponseEntity<Map<String, Object>> teamReport() {
        return ResponseEntity.ok(Map.of("total_teams", teamRepository.count()));
    }
}
