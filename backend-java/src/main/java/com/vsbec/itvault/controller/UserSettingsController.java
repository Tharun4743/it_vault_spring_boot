package com.vsbec.itvault.controller;

import com.vsbec.itvault.entity.User;
import com.vsbec.itvault.exception.BadRequestException;
import com.vsbec.itvault.exception.ResourceNotFoundException;
import com.vsbec.itvault.integration.TelegramService;
import com.vsbec.itvault.repository.UserRepository;
import com.vsbec.itvault.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api")
public class UserSettingsController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthService authService;
    private final TelegramService telegramService;

    public UserSettingsController(UserRepository userRepository,
                                  PasswordEncoder passwordEncoder,
                                  AuthService authService,
                                  TelegramService telegramService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authService = authService;
        this.telegramService = telegramService;
    }

    @PutMapping("/settings/change-password")
    public ResponseEntity<Map<String, Object>> changePassword(
            @RequestBody Map<String, String> body,
            Authentication auth) {
        UUID userId = (UUID) auth.getPrincipal();
        String currentPassword = body.get("currentPassword");
        String newPassword = body.get("newPassword");
        if (newPassword == null || newPassword.length() < 6) {
            throw new BadRequestException("New password must be at least 6 characters");
        }
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        if (!passwordEncoder.matches(currentPassword, user.getPassword())) {
            throw new BadRequestException("Current password is incorrect");
        }
        user.setPassword(passwordEncoder.encode(newPassword));
        user.setUpdatedAt(Instant.now());
        userRepository.save(user);
        return ResponseEntity.ok(Map.of("updated", true));
    }

    @PutMapping("/settings/profile")
    public ResponseEntity<Map<String, Object>> updateProfile(
            @RequestBody Map<String, String> body,
            Authentication auth) {
        UUID userId = (UUID) auth.getPrincipal();
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        if (body.containsKey("full_name")) user.setFullName(body.get("full_name"));
        if (body.containsKey("phone")) user.setPhone(body.get("phone"));
        if (body.containsKey("bio")) user.setBio(body.get("bio"));
        if (body.containsKey("github_url")) user.setGithubUrl(body.get("github_url"));
        if (body.containsKey("linkedin_url")) user.setLinkedinUrl(body.get("linkedin_url"));
        if (body.containsKey("leetcode_url")) user.setLeetcodeUrl(body.get("leetcode_url"));
        user.setUpdatedAt(Instant.now());
        userRepository.save(user);
        return ResponseEntity.ok(authService.toSafeUserMap(user));
    }

    @PostMapping("/student/link-telegram")
    public ResponseEntity<Map<String, Object>> linkTelegram(
            @RequestBody Map<String, String> body,
            Authentication auth) {
        UUID userId = (UUID) auth.getPrincipal();
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        user.setTelegramChatId(body.get("chat_id"));
        user.setTelegramUsername(body.get("username"));
        user.setUpdatedAt(Instant.now());
        userRepository.save(user);
        return ResponseEntity.ok(Map.of("linked", true));
    }

    @DeleteMapping("/student/unlink-telegram")
    public ResponseEntity<Map<String, Object>> unlinkTelegram(Authentication auth) {
        UUID userId = (UUID) auth.getPrincipal();
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        user.setTelegramChatId(null);
        user.setTelegramUsername(null);
        user.setUpdatedAt(Instant.now());
        userRepository.save(user);
        return ResponseEntity.ok(Map.of("unlinked", true));
    }

    @PostMapping("/telegram/test")
    public ResponseEntity<Map<String, Object>> testTelegram(@RequestBody(required = false) Map<String, String> body) {
        String chatId = body != null ? body.get("chat_id") : null;
        boolean sent = telegramService.sendMessage(chatId, "VSBEC IT Vault Spring Boot Telegram test OK");
        return ResponseEntity.ok(Map.of("sent", sent, "configured", telegramService.isConfigured()));
    }
}
