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
    private final DepartmentRepository departmentRepository;
    private final AcademicClassRepository classRepository;
    private final TaskRepository taskRepository;
    private final TaskSubmissionRepository submissionRepository;

    public AdminController(SystemSettingRepository settingRepository,
                           UserRepository userRepository,
                           DepartmentRepository departmentRepository,
                           AcademicClassRepository classRepository,
                           TaskRepository taskRepository,
                           TaskSubmissionRepository submissionRepository) {
        this.settingRepository = settingRepository;
        this.userRepository = userRepository;
        this.departmentRepository = departmentRepository;
        this.classRepository = classRepository;
        this.taskRepository = taskRepository;
        this.submissionRepository = submissionRepository;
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
        return ResponseEntity.ok(Map.of(
                "timestamp", Instant.now().toString(),
                "departments", departmentRepository.count(),
                "classes", classRepository.count(),
                "users", userRepository.count(),
                "tasks", taskRepository.count(),
                "submissions", submissionRepository.count()
        ));
    }
}
