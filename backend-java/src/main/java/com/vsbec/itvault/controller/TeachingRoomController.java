package com.vsbec.itvault.controller;

import com.vsbec.itvault.entity.TeachingRoom;
import com.vsbec.itvault.exception.ResourceNotFoundException;
import com.vsbec.itvault.repository.TeachingRoomRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/teaching/rooms")
public class TeachingRoomController {

    private final TeachingRoomRepository roomRepository;

    public TeachingRoomController(TeachingRoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    @GetMapping
    public ResponseEntity<List<TeachingRoom>> listActive() {
        return ResponseEntity.ok(roomRepository.findByStatusOrderByCreatedAtDesc("ACTIVE"));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('SUPREME_ADMIN','HOD','CLASS_ADVISOR','FACULTY')")
    public ResponseEntity<TeachingRoom> create(@RequestBody Map<String, String> body, Authentication auth) {
        TeachingRoom room = new TeachingRoom();
        room.setCode(UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        room.setTitle(body.getOrDefault("title", "Live Teaching Session"));
        room.setHostId((UUID) auth.getPrincipal());
        room.setStatus("ACTIVE");
        room.setCreatedAt(Instant.now());
        return ResponseEntity.ok(roomRepository.save(room));
    }

    @PostMapping("/{code}/join")
    public ResponseEntity<TeachingRoom> join(@PathVariable String code) {
        TeachingRoom room = roomRepository.findByCode(code)
                .orElseThrow(() -> new ResourceNotFoundException("Teaching room not found"));
        return ResponseEntity.ok(room);
    }

    @PostMapping("/{code}/end")
    @PreAuthorize("hasAnyRole('SUPREME_ADMIN','HOD','CLASS_ADVISOR','FACULTY')")
    public ResponseEntity<TeachingRoom> end(@PathVariable String code) {
        TeachingRoom room = roomRepository.findByCode(code)
                .orElseThrow(() -> new ResourceNotFoundException("Teaching room not found"));
        room.setStatus("ENDED");
        room.setEndedAt(Instant.now());
        return ResponseEntity.ok(roomRepository.save(room));
    }
}
