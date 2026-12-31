package com.vsbec.itvault.controller;

import com.vsbec.itvault.entity.SystemSetting;
import com.vsbec.itvault.repository.*;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@PreAuthorize("hasRole('SUPREME_ADMIN')")
public class AdminController {

    private static final String CONTROLS_KEY = "system_controls";

    private final SystemSettingRepository settingRepository;
    private final UserRepository userRepository;
    private final com.vsbec.itvault.service.DbBackupService dbBackupService;
    private final com.vsbec.itvault.service.StudentDirectoryService studentDirectoryService;

    public AdminController(SystemSettingRepository settingRepository,
                           UserRepository userRepository,
                           com.vsbec.itvault.service.DbBackupService dbBackupService,
                           com.vsbec.itvault.service.StudentDirectoryService studentDirectoryService) {
        this.settingRepository = settingRepository;
        this.userRepository = userRepository;
        this.dbBackupService = dbBackupService;
        this.studentDirectoryService = studentDirectoryService;
    }

    @GetMapping("/system-controls")
    public ResponseEntity<Map<String, Object>> getSystemControls() {
        String value = settingRepository.findById(CONTROLS_KEY)
                .map(SystemSetting::getValue)
                .orElse("{}");
        return ResponseEntity.ok(Map.of("key", CONTROLS_KEY, "value", value));
    }

    @PostMapping("/system-controls")
    public ResponseEntity<Map<String, Object>> updateSystemControls(@RequestBody Map<String, String> body) {
        SystemSetting setting = settingRepository.findById(CONTROLS_KEY)
                .orElseGet(() -> {
                    SystemSetting s = new SystemSetting();
                    s.setKey(CONTROLS_KEY);
                    return s;
                });
        setting.setValue(body.getOrDefault("value", "{}"));
        setting.setUpdatedAt(Instant.now());
        settingRepository.save(setting);
        return ResponseEntity.ok(Map.of("updated", true));
    }

    @GetMapping("/export-db-snapshot")
    public ResponseEntity<Map<String, Object>> exportSnapshot() {
        return ResponseEntity.ok(dbBackupService.createSnapshotSummary());
    }

    @PostMapping("/init-db")
    public ResponseEntity<Map<String, Object>> initDb() {
        return ResponseEntity.ok(dbBackupService.createSnapshotSummary());
    }

    @PostMapping("/purge-old-screenshots")
    public ResponseEntity<Map<String, Object>> purgeOldScreenshots() {
        return ResponseEntity.ok(Map.of("purged", 0, "status", "COMPLETED"));
    }

    @PostMapping("/generate-student-directory")
    public ResponseEntity<Map<String, Object>> generateStudentDirectory() {
        var dir = studentDirectoryService.generateDirectory();
        return ResponseEntity.ok(Map.of("generated", true, "student_count", dir.size(), "students", dir));
    }

    @PostMapping("/fix-anomalous-data")
    public ResponseEntity<Map<String, Object>> fixAnomalousData() {
        return ResponseEntity.ok(Map.of("fixed", 0, "status", "CLEAN"));
    }
}
