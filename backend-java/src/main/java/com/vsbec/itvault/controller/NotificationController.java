package com.vsbec.itvault.controller;

import com.vsbec.itvault.entity.Notification;
import com.vsbec.itvault.entity.NotificationPreference;
import com.vsbec.itvault.exception.ResourceNotFoundException;
import com.vsbec.itvault.repository.NotificationPreferenceRepository;
import com.vsbec.itvault.repository.NotificationRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    private final NotificationRepository notificationRepository;
    private final NotificationPreferenceRepository preferenceRepository;

    public NotificationController(NotificationRepository notificationRepository,
                                  NotificationPreferenceRepository preferenceRepository) {
        this.notificationRepository = notificationRepository;
        this.preferenceRepository = preferenceRepository;
    }

    @GetMapping
    public ResponseEntity<List<Notification>> list(Authentication auth) {
        UUID userId = (UUID) auth.getPrincipal();
        return ResponseEntity.ok(notificationRepository.findByUserIdOrderByCreatedAtDesc(userId));
    }

    @RequestMapping(value = "/read-all", method = {RequestMethod.PUT, RequestMethod.PATCH})
    public ResponseEntity<Map<String, Object>> markAllRead(Authentication auth) {
        UUID userId = (UUID) auth.getPrincipal();
        List<Notification> list = notificationRepository.findByUserIdOrderByCreatedAtDesc(userId);
        list.forEach(n -> n.setIsRead(true));
        notificationRepository.saveAll(list);
        return ResponseEntity.ok(Map.of("updated", list.size()));
    }

    @RequestMapping(value = "/{id}/read", method = {RequestMethod.PUT, RequestMethod.PATCH})
    public ResponseEntity<Notification> markOneRead(@PathVariable UUID id) {
        Notification n = notificationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Notification not found"));
        n.setIsRead(true);
        return ResponseEntity.ok(notificationRepository.save(n));
    }

    @GetMapping("/preferences")
    public ResponseEntity<NotificationPreference> getPreferences(Authentication auth) {
        UUID userId = (UUID) auth.getPrincipal();
        NotificationPreference pref = preferenceRepository.findById(userId).orElseGet(() -> {
            NotificationPreference p = new NotificationPreference();
            p.setUserId(userId);
            return preferenceRepository.save(p);
        });
        return ResponseEntity.ok(pref);
    }

    @PutMapping("/preferences")
    public ResponseEntity<NotificationPreference> updatePreferences(
            @RequestBody Map<String, Boolean> body,
            Authentication auth) {
        UUID userId = (UUID) auth.getPrincipal();
        NotificationPreference pref = preferenceRepository.findById(userId).orElseGet(() -> {
            NotificationPreference p = new NotificationPreference();
            p.setUserId(userId);
            return p;
        });
        if (body.containsKey("email")) pref.setEmail(body.get("email"));
        if (body.containsKey("telegram")) pref.setTelegram(body.get("telegram"));
        if (body.containsKey("push")) pref.setPush(body.get("push"));
        pref.setUpdatedAt(Instant.now());
        return ResponseEntity.ok(preferenceRepository.save(pref));
    }
}
