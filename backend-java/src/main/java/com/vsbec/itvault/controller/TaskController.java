package com.vsbec.itvault.controller;

import com.vsbec.itvault.entity.Task;
import com.vsbec.itvault.entity.User;
import com.vsbec.itvault.exception.ResourceNotFoundException;
import com.vsbec.itvault.repository.TaskRepository;
import com.vsbec.itvault.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    private final com.vsbec.itvault.repository.TaskSubmissionRepository submissionRepository;
    private final com.vsbec.itvault.service.TaskDeadlineBackupService backupService;

    public TaskController(TaskRepository taskRepository,
                          UserRepository userRepository,
                          com.vsbec.itvault.repository.TaskSubmissionRepository submissionRepository,
                          com.vsbec.itvault.service.TaskDeadlineBackupService backupService) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
        this.submissionRepository = submissionRepository;
        this.backupService = backupService;
    }

    @GetMapping
    public ResponseEntity<List<Task>> listTasks() {
        return ResponseEntity.ok(taskRepository.findAllByOrderByCreatedAtDesc());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Task> getTask(@PathVariable UUID id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found"));
        return ResponseEntity.ok(task);
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('SUPREME_ADMIN','HOD','CLASS_ADVISOR','COORDINATOR')")
    public ResponseEntity<Task> createTask(@RequestBody Task task, Authentication auth) {
        UUID creatorId = (UUID) auth.getPrincipal();
        User creator = userRepository.findById(creatorId)
                .orElseThrow(() -> new ResourceNotFoundException("Creator not found"));
        task.setCreatedBy(creator);
        task.setCreatedAt(Instant.now());
        task.setUpdatedAt(Instant.now());
        if (task.getStatus() == null || task.getStatus().isBlank()) {
            task.setStatus("OPEN");
        }
        return ResponseEntity.ok(taskRepository.save(task));
    }

    @PatchMapping("/{id}/status")
    @PreAuthorize("hasAnyRole('SUPREME_ADMIN','HOD','CLASS_ADVISOR')")
    public ResponseEntity<Task> updateStatus(@PathVariable UUID id, @RequestBody Map<String, String> body) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found"));
        task.setStatus(body.getOrDefault("status", task.getStatus()));
        task.setUpdatedAt(Instant.now());
        return ResponseEntity.ok(taskRepository.save(task));
    }

    @PatchMapping("/{id}/reopen")
    @PreAuthorize("hasAnyRole('SUPREME_ADMIN','HOD','CLASS_ADVISOR')")
    public ResponseEntity<Task> reopenTask(@PathVariable UUID id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found"));
        task.setStatus("OPEN");
        task.setUpdatedAt(Instant.now());
        return ResponseEntity.ok(taskRepository.save(task));
    }

    @GetMapping("/{id}/pending-students")
    @PreAuthorize("hasAnyRole('SUPREME_ADMIN','HOD','CLASS_ADVISOR','COORDINATOR')")
    public ResponseEntity<List<User>> pendingStudents(@PathVariable UUID id) {
        if (!taskRepository.existsById(id)) {
            throw new ResourceNotFoundException("Task not found");
        }
        var submittedIds = submissionRepository.findByTaskId(id).stream()
                .map(s -> s.getUser().getId())
                .collect(java.util.stream.Collectors.toSet());
        List<User> pending = userRepository.findByRole("STUDENT").stream()
                .filter(u -> !submittedIds.contains(u.getId()))
                .toList();
        return ResponseEntity.ok(pending);
    }

    @PostMapping("/{id}/send-pending-reminder")
    @PreAuthorize("hasAnyRole('SUPREME_ADMIN','HOD','CLASS_ADVISOR')")
    public ResponseEntity<Map<String, Object>> sendPendingReminder(@PathVariable UUID id) {
        if (!taskRepository.existsById(id)) {
            throw new ResourceNotFoundException("Task not found");
        }
        return ResponseEntity.ok(Map.of("queued", true, "task_id", id));
    }

    @PostMapping("/{id}/backup")
    @PreAuthorize("hasAnyRole('SUPREME_ADMIN','HOD','CLASS_ADVISOR')")
    public ResponseEntity<Map<String, Object>> backupTask(@PathVariable UUID id) {
        return ResponseEntity.ok(backupService.backupTask(id));
    }

    @GetMapping("/{id}/backup/download")
    @PreAuthorize("hasAnyRole('SUPREME_ADMIN','HOD','CLASS_ADVISOR')")
    public ResponseEntity<Map<String, Object>> downloadBackup(@PathVariable UUID id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found"));
        return ResponseEntity.ok(Map.of("task", task, "submissions", submissionRepository.findByTaskId(id)));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPREME_ADMIN','HOD')")
    public ResponseEntity<Map<String, Object>> deleteTask(@PathVariable UUID id) {
        if (!taskRepository.existsById(id)) {
            throw new ResourceNotFoundException("Task not found");
        }
        taskRepository.deleteById(id);
        return ResponseEntity.ok(Map.of("deleted", true));
    }
}
