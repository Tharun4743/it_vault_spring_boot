package com.vsbec.itvault.controller;

import com.vsbec.itvault.entity.SystemSetting;
import com.vsbec.itvault.integration.TelegramService;
import com.vsbec.itvault.repository.SystemSettingRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.Map;

@RestController
@RequestMapping("/api/telegram")
public class TelegramController {

    private static final String GROUP_CHAT_KEY = "telegram_group_chat_id";
    private final TelegramService telegramService;
    private final SystemSettingRepository settingRepository;
    private final com.vsbec.itvault.repository.TaskRepository taskRepository;
    private final com.vsbec.itvault.repository.TaskSubmissionRepository submissionRepository;

    public TelegramController(TelegramService telegramService,
                              SystemSettingRepository settingRepository,
                              com.vsbec.itvault.repository.TaskRepository taskRepository,
                              com.vsbec.itvault.repository.TaskSubmissionRepository submissionRepository) {
        this.telegramService = telegramService;
        this.settingRepository = settingRepository;
        this.taskRepository = taskRepository;
        this.submissionRepository = submissionRepository;
    }

    @PostMapping("/set-group-chat")
    @PreAuthorize("hasAnyRole('SUPREME_ADMIN','HOD')")
    public ResponseEntity<Map<String, Object>> setGroupChat(@RequestBody Map<String, String> body) {
        String chatId = body.getOrDefault("chat_id", "");
        SystemSetting setting = settingRepository.findById(GROUP_CHAT_KEY)
                .orElseGet(() -> {
                    SystemSetting s = new SystemSetting();
                    s.setKey(GROUP_CHAT_KEY);
                    return s;
                });
        setting.setValue(chatId);
        setting.setUpdatedAt(Instant.now());
        settingRepository.save(setting);
        return ResponseEntity.ok(Map.of("saved", true, "chat_id", chatId));
    }

    @PostMapping("/send-group-summary")
    @PreAuthorize("hasAnyRole('SUPREME_ADMIN','HOD','CLASS_ADVISOR')")
    public ResponseEntity<Map<String, Object>> sendGroupSummary(@RequestBody(required = false) Map<String, String> body) {
        long openTasks = taskRepository.countByStatus("OPEN");
        long verified = submissionRepository.countByStatus("VERIFIED");
        long pending = submissionRepository.countByStatus("SUBMITTED");
        String defaultMsg = "<b>VSBEC IT Vault Summary</b>\nOpen Tasks: " + openTasks
                + "\nPending Review: " + pending
                + "\nVerified: " + verified;
        String text = body != null && body.get("message") != null ? body.get("message") : defaultMsg;
        String chatId = settingRepository.findById(GROUP_CHAT_KEY).map(SystemSetting::getValue).orElse(null);
        boolean sent = telegramService.sendMessage(chatId, text);
        return ResponseEntity.ok(Map.of("sent", sent, "open_tasks", openTasks, "verified", verified));
    }

    @PostMapping("/send-deadline-alert")
    @PreAuthorize("hasAnyRole('SUPREME_ADMIN','HOD','CLASS_ADVISOR')")
    public ResponseEntity<Map<String, Object>> sendDeadlineAlert(@RequestBody Map<String, String> body) {
        boolean sent = telegramService.sendMessage(body.get("chat_id"), body.getOrDefault("message", "Task deadline reminder"));
        return ResponseEntity.ok(Map.of("sent", sent));
    }

    @PostMapping("/send-reminders")
    @PreAuthorize("hasAnyRole('SUPREME_ADMIN','HOD','CLASS_ADVISOR')")
    public ResponseEntity<Map<String, Object>> sendReminders(@RequestBody(required = false) Map<String, String> body) {
        String msg = body != null ? body.getOrDefault("message", "Pending task reminder") : "Pending task reminder";
        boolean sent = telegramService.sendMessage(null, msg);
        return ResponseEntity.ok(Map.of("sent", sent));
    }

    @PostMapping("/broadcast")
    @PreAuthorize("hasAnyRole('SUPREME_ADMIN','HOD')")
    public ResponseEntity<Map<String, Object>> broadcast(@RequestBody Map<String, String> body) {
        boolean sent = telegramService.sendMessage(null, body.getOrDefault("message", ""));
        return ResponseEntity.ok(Map.of("sent", sent));
    }

    @PostMapping("/webhook")
    public ResponseEntity<Map<String, Object>> webhook(@RequestBody(required = false) Map<String, Object> update) {
        return ResponseEntity.ok(Map.of("ok", true));
    }

    @GetMapping("/webhook-info")
    @PreAuthorize("hasRole('SUPREME_ADMIN')")
    public ResponseEntity<Map<String, Object>> webhookInfo() {
        return ResponseEntity.ok(Map.of("configured", telegramService.isConfigured()));
    }

    @PostMapping("/set-webhook")
    @PreAuthorize("hasRole('SUPREME_ADMIN')")
    public ResponseEntity<Map<String, Object>> setWebhook(@RequestBody Map<String, String> body) {
        return ResponseEntity.ok(Map.of("configured", telegramService.isConfigured(), "url", body.getOrDefault("url", "")));
    }

    @PostMapping("/delete-webhook")
    @PreAuthorize("hasRole('SUPREME_ADMIN')")
    public ResponseEntity<Map<String, Object>> deleteWebhook() {
        return ResponseEntity.ok(Map.of("deleted", true));
    }
}
