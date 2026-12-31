package com.vsbec.itvault.controller;

import com.vsbec.itvault.entity.SystemSetting;
import com.vsbec.itvault.repository.SystemSettingRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.Map;

@RestController
@RequestMapping("/api/reminders")
public class ReminderSettingsController {

    private static final String SETTINGS_KEY = "reminder_settings";
    private final SystemSettingRepository settingRepository;

    public ReminderSettingsController(SystemSettingRepository settingRepository) {
        this.settingRepository = settingRepository;
    }

    @GetMapping("/settings")
    public ResponseEntity<Map<String, Object>> getSettings() {
        String value = settingRepository.findById(SETTINGS_KEY)
                .map(SystemSetting::getValue)
                .orElse("{}");
        return ResponseEntity.ok(Map.of("key", SETTINGS_KEY, "value", value));
    }

    @PutMapping("/settings")
    @PreAuthorize("hasAnyRole('SUPREME_ADMIN','HOD','CLASS_ADVISOR')")
    public ResponseEntity<Map<String, Object>> updateSettings(@RequestBody Map<String, String> body) {
        SystemSetting setting = settingRepository.findById(SETTINGS_KEY)
                .orElseGet(() -> {
                    SystemSetting s = new SystemSetting();
                    s.setKey(SETTINGS_KEY);
                    return s;
                });
        setting.setValue(body.getOrDefault("value", "{}"));
        setting.setUpdatedAt(Instant.now());
        settingRepository.save(setting);
        return ResponseEntity.ok(Map.of("updated", true));
    }
}
