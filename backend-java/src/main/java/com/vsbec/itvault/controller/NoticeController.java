package com.vsbec.itvault.controller;

import com.vsbec.itvault.entity.Notice;
import com.vsbec.itvault.exception.ResourceNotFoundException;
import com.vsbec.itvault.repository.NoticeRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/notices")
public class NoticeController {

    private final NoticeRepository noticeRepository;
    private final com.vsbec.itvault.integration.TelegramService telegramService;

    public NoticeController(NoticeRepository noticeRepository,
                            com.vsbec.itvault.integration.TelegramService telegramService) {
        this.noticeRepository = noticeRepository;
        this.telegramService = telegramService;
    }

    @GetMapping
    public ResponseEntity<List<Notice>> list() {
        return ResponseEntity.ok(noticeRepository.findAllByOrderByIsPinnedDescCreatedAtDesc());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Notice> get(@PathVariable UUID id) {
        return ResponseEntity.ok(noticeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Notice not found")));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('SUPREME_ADMIN','HOD','CLASS_ADVISOR','FACULTY')")
    public ResponseEntity<Notice> create(@RequestBody Notice notice, Authentication auth) {
        notice.setCreatedBy((UUID) auth.getPrincipal());
        notice.setCreatedAt(Instant.now());
        notice.setUpdatedAt(Instant.now());
        return ResponseEntity.ok(noticeRepository.save(notice));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPREME_ADMIN','HOD','CLASS_ADVISOR','FACULTY')")
    public ResponseEntity<Notice> update(@PathVariable UUID id, @RequestBody Notice body) {
        Notice existing = noticeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Notice not found"));
        if (body.getTitle() != null) existing.setTitle(body.getTitle());
        if (body.getContent() != null) existing.setContent(body.getContent());
        if (body.getCategory() != null) existing.setCategory(body.getCategory());
        if (body.getPriority() != null) existing.setPriority(body.getPriority());
        if (body.getAttachmentUrl() != null) existing.setAttachmentUrl(body.getAttachmentUrl());
        existing.setUpdatedAt(Instant.now());
        return ResponseEntity.ok(noticeRepository.save(existing));
    }

    @PatchMapping("/{id}/pin")
    @PreAuthorize("hasAnyRole('SUPREME_ADMIN','HOD','CLASS_ADVISOR')")
    public ResponseEntity<Notice> togglePin(@PathVariable UUID id) {
        Notice existing = noticeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Notice not found"));
        existing.setIsPinned(!existing.getIsPinned());
        existing.setUpdatedAt(Instant.now());
        return ResponseEntity.ok(noticeRepository.save(existing));
    }

    @PostMapping("/upload")
    @PreAuthorize("hasAnyRole('SUPREME_ADMIN','HOD','CLASS_ADVISOR','FACULTY')")
    public ResponseEntity<Map<String, Object>> uploadAttachment(@RequestBody(required = false) Map<String, Object> body) {
        return ResponseEntity.ok(Map.of("uploaded", true));
    }

    @PostMapping("/{id}/broadcast")
    @PreAuthorize("hasAnyRole('SUPREME_ADMIN','HOD','CLASS_ADVISOR')")
    public ResponseEntity<Map<String, Object>> broadcast(@PathVariable UUID id) {
        Notice notice = noticeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Notice not found"));
        boolean sent = telegramService.sendMessage(null, "<b>" + notice.getTitle() + "</b>\n" + (notice.getContent() == null ? "" : notice.getContent()));
        return ResponseEntity.ok(Map.of("sent", sent, "configured", telegramService.isConfigured()));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPREME_ADMIN','HOD','CLASS_ADVISOR')")
    public ResponseEntity<Map<String, Object>> delete(@PathVariable UUID id) {
        if (!noticeRepository.existsById(id)) {
            throw new ResourceNotFoundException("Notice not found");
        }
        noticeRepository.deleteById(id);
        return ResponseEntity.ok(Map.of("deleted", true));
    }
}
