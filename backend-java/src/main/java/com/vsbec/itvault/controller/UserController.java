package com.vsbec.itvault.controller;

import com.vsbec.itvault.entity.User;
import com.vsbec.itvault.exception.BadRequestException;
import com.vsbec.itvault.exception.ResourceNotFoundException;
import com.vsbec.itvault.repository.UserRepository;
import com.vsbec.itvault.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api")
public class UserController {

    private final UserRepository userRepository;
    private final AuthService authService;
    private final PasswordEncoder passwordEncoder;

    public UserController(UserRepository userRepository,
                          AuthService authService,
                          PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.authService = authService;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/users")
    @PreAuthorize("hasAnyRole('SUPREME_ADMIN','HOD','CLASS_ADVISOR','FACULTY')")
    public ResponseEntity<List<Map<String, Object>>> listUsers(
            @RequestParam(required = false) String role,
            @RequestParam(required = false) UUID classId,
            @RequestParam(required = false) UUID departmentId) {
        List<User> users;
        if (classId != null) {
            users = userRepository.findByAcademicClassId(classId);
        } else if (departmentId != null) {
            users = userRepository.findByDepartmentId(departmentId);
        } else if (role != null && !role.isBlank()) {
            users = userRepository.findByRole(role);
        } else {
            users = userRepository.findAll();
        }
        return ResponseEntity.ok(users.stream().map(authService::toSafeUserMap).toList());
    }

    @GetMapping("/my-class")
    public ResponseEntity<Map<String, Object>> myClass(Authentication auth) {
        UUID userId = (UUID) auth.getPrincipal();
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        if (user.getAcademicClass() == null) {
            return ResponseEntity.ok(Map.of("class", Map.of(), "students", List.of()));
        }
        UUID classId = user.getAcademicClass().getId();
        List<Map<String, Object>> students = userRepository.findByAcademicClassId(classId)
                .stream()
                .filter(u -> "STUDENT".equals(u.getRole()))
                .map(authService::toSafeUserMap)
                .toList();
        return ResponseEntity.ok(Map.of(
                "class", user.getAcademicClass(),
                "students", students
        ));
    }

    @PatchMapping("/users/{id}/coordinator")
    @PreAuthorize("hasAnyRole('SUPREME_ADMIN','HOD','CLASS_ADVISOR')")
    public ResponseEntity<Map<String, Object>> toggleCoordinator(
            @PathVariable UUID id,
            @RequestBody Map<String, Boolean> body) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        boolean isCoord = Boolean.TRUE.equals(body.getOrDefault("is_coordinator", !user.getIsCoordinator()));
        user.setIsCoordinator(isCoord);
        user.setUpdatedAt(Instant.now());
        userRepository.save(user);
        return ResponseEntity.ok(authService.toSafeUserMap(user));
    }

    @PatchMapping("/users/{id}/reset-password")
    @PreAuthorize("hasAnyRole('SUPREME_ADMIN','HOD','CLASS_ADVISOR')")
    public ResponseEntity<Map<String, Object>> resetPassword(
            @PathVariable UUID id,
            @RequestBody Map<String, String> body) {
        String newPassword = body.get("password");
        if (newPassword == null || newPassword.length() < 6) {
            throw new BadRequestException("Password must be at least 6 characters");
        }
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        user.setPassword(passwordEncoder.encode(newPassword));
        user.setUpdatedAt(Instant.now());
        userRepository.save(user);
        return ResponseEntity.ok(Map.of("reset", true));
    }

    @PostMapping("/users")
    @PreAuthorize("hasAnyRole('SUPREME_ADMIN','HOD','CLASS_ADVISOR')")
    public ResponseEntity<Map<String, Object>> createUser(@RequestBody Map<String, String> body) {
        String username = body.get("username");
        String fullName = body.get("full_name");
        String role = body.getOrDefault("role", "STUDENT");
        String rawPassword = body.get("password");
        if (username == null || fullName == null || rawPassword == null || rawPassword.length() < 6) {
            throw new BadRequestException("username, full_name, and password (6+ chars) are required");
        }
        User user = new User();
        user.setUsername(username);
        user.setFullName(fullName);
        user.setEmail(body.get("email"));
        user.setRole(role);
        user.setRegisterNumber(body.get("register_number"));
        user.setPassword(passwordEncoder.encode(rawPassword));
        user.setIsApproved(true);
        user.setStatus("ACTIVE");
        user.setCreatedAt(Instant.now());
        user.setUpdatedAt(Instant.now());
        return ResponseEntity.ok(authService.toSafeUserMap(userRepository.save(user)));
    }

    @PostMapping("/students/bulk")
    @PreAuthorize("hasAnyRole('SUPREME_ADMIN','HOD','CLASS_ADVISOR')")
    public ResponseEntity<Map<String, Object>> bulkCreateStudents(@RequestBody List<Map<String, String>> students) {
        int created = 0;
        for (Map<String, String> s : students) {
            String username = s.getOrDefault("username", s.get("register_number"));
            String rawPassword = s.get("password");
            if (username == null || rawPassword == null || rawPassword.length() < 6) continue;
            if (userRepository.findByUsername(username).isPresent()) continue;
            User user = new User();
            user.setUsername(username);
            user.setRegisterNumber(s.getOrDefault("register_number", username));
            user.setFullName(s.getOrDefault("full_name", username));
            user.setEmail(s.get("email"));
            user.setRole("STUDENT");
            user.setPassword(passwordEncoder.encode(rawPassword));
            user.setIsApproved(true);
            user.setStatus("ACTIVE");
            userRepository.save(user);
            created++;
        }
        return ResponseEntity.ok(Map.of("created", created));
    }

    @DeleteMapping("/users/{id}")
    @PreAuthorize("hasAnyRole('SUPREME_ADMIN','HOD')")
    public ResponseEntity<Map<String, Object>> deleteUser(@PathVariable UUID id) {
        if (!userRepository.existsById(id)) {
            throw new ResourceNotFoundException("User not found");
        }
        userRepository.deleteById(id);
        return ResponseEntity.ok(Map.of("deleted", true));
    }

    @GetMapping("/advisor/pending-students")
    @PreAuthorize("hasAnyRole('CLASS_ADVISOR','HOD','SUPREME_ADMIN')")
    public ResponseEntity<List<Map<String, Object>>> listPendingStudents() {
        List<Map<String, Object>> pending = userRepository.findByRoleAndIsApprovedFalse("STUDENT")
                .stream().map(authService::toSafeUserMap).toList();
        return ResponseEntity.ok(pending);
    }

    @PostMapping("/advisor/pending-students/{id}/approve")
    @PreAuthorize("hasAnyRole('CLASS_ADVISOR','HOD','SUPREME_ADMIN')")
    public ResponseEntity<Map<String, Object>> approveStudent(@PathVariable UUID id) {
        User student = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));
        student.setIsApproved(true);
        student.setRejectionReason(null);
        student.setStatus("ACTIVE");
        student.setUpdatedAt(Instant.now());
        userRepository.save(student);
        return ResponseEntity.ok(authService.toSafeUserMap(student));
    }

    @PostMapping("/advisor/pending-students/{id}/reject")
    @PreAuthorize("hasAnyRole('CLASS_ADVISOR','HOD','SUPREME_ADMIN')")
    public ResponseEntity<Map<String, Object>> rejectStudent(
            @PathVariable UUID id,
            @RequestBody(required = false) Map<String, String> body) {
        User student = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));
        student.setIsApproved(false);
        student.setStatus("REJECTED");
        student.setRejectionReason(body != null ? body.getOrDefault("reason", "Rejected by advisor") : "Rejected by advisor");
        student.setUpdatedAt(Instant.now());
        userRepository.save(student);
        return ResponseEntity.ok(authService.toSafeUserMap(student));
    }
}
