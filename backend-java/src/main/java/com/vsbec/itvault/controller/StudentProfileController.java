package com.vsbec.itvault.controller;

import com.vsbec.itvault.entity.User;
import com.vsbec.itvault.exception.ResourceNotFoundException;
import com.vsbec.itvault.repository.TaskSubmissionRepository;
import com.vsbec.itvault.repository.UserRepository;
import com.vsbec.itvault.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api")
public class StudentProfileController {

    private final UserRepository userRepository;
    private final TaskSubmissionRepository submissionRepository;
    private final com.vsbec.itvault.repository.StudentPortfolioItemRepository portfolioItemRepository;
    private final AuthService authService;

    public StudentProfileController(UserRepository userRepository,
                                    TaskSubmissionRepository submissionRepository,
                                    com.vsbec.itvault.repository.StudentPortfolioItemRepository portfolioItemRepository,
                                    AuthService authService) {
        this.userRepository = userRepository;
        this.submissionRepository = submissionRepository;
        this.portfolioItemRepository = portfolioItemRepository;
        this.authService = authService;
    }

    @GetMapping("/student/profile")
    public ResponseEntity<Map<String, Object>> myProfile(Authentication auth) {
        UUID userId = (UUID) auth.getPrincipal();
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        return ResponseEntity.ok(buildProfile(user));
    }

    @GetMapping("/student/profile/{studentId}")
    public ResponseEntity<Map<String, Object>> studentProfile(@PathVariable UUID studentId) {
        User user = userRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));
        return ResponseEntity.ok(buildProfile(user));
    }

    @GetMapping("/public/portfolio/{regno}")
    public ResponseEntity<Map<String, Object>> publicPortfolio(@PathVariable String regno) {
        User user = userRepository.findByRegisterNumber(regno)
                .orElseThrow(() -> new ResourceNotFoundException("Student portfolio not found"));
        return ResponseEntity.ok(buildProfile(user));
    }

    @PutMapping("/student/profile/personal")
    public ResponseEntity<Map<String, Object>> updatePersonal(
            @RequestBody Map<String, String> body,
            Authentication auth) {
        UUID userId = (UUID) auth.getPrincipal();
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        if (body.containsKey("full_name")) user.setFullName(body.get("full_name"));
        if (body.containsKey("phone")) user.setPhone(body.get("phone"));
        if (body.containsKey("bio")) user.setBio(body.get("bio"));
        if (body.containsKey("gender")) user.setGender(body.get("gender"));
        user.setUpdatedAt(Instant.now());
        userRepository.save(user);
        return ResponseEntity.ok(buildProfile(user));
    }

    @PutMapping("/student/profile/coding-profiles")
    public ResponseEntity<Map<String, Object>> updateCodingProfiles(
            @RequestBody Map<String, String> body,
            Authentication auth) {
        UUID userId = (UUID) auth.getPrincipal();
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        if (body.containsKey("github_url")) user.setGithubUrl(body.get("github_url"));
        if (body.containsKey("linkedin_url")) user.setLinkedinUrl(body.get("linkedin_url"));
        if (body.containsKey("leetcode_url")) user.setLeetcodeUrl(body.get("leetcode_url"));
        user.setUpdatedAt(Instant.now());
        userRepository.save(user);
        return ResponseEntity.ok(buildProfile(user));
    }

    @PostMapping("/student/bulk-profiles")
    public ResponseEntity<Map<String, Object>> bulkProfiles(@RequestBody Map<String, Object> body) {
        return ResponseEntity.ok(Map.of("profiles", java.util.List.of()));
    }

    @PostMapping("/student/profile/avatar")
    public ResponseEntity<Map<String, Object>> uploadAvatar(@RequestBody(required = false) Map<String, String> body) {
        return ResponseEntity.ok(Map.of("updated", true));
    }

    @PatchMapping("/student/profile/public-portfolio")
    public ResponseEntity<Map<String, Object>> togglePublicPortfolio(@RequestBody Map<String, Boolean> body) {
        return ResponseEntity.ok(Map.of("updated", true));
    }

    @PostMapping("/student/profile/{section}")
    public ResponseEntity<com.vsbec.itvault.entity.StudentPortfolioItem> addPortfolioItem(
            @PathVariable String section,
            @RequestBody Map<String, String> body,
            Authentication auth) {
        com.vsbec.itvault.entity.StudentPortfolioItem item = new com.vsbec.itvault.entity.StudentPortfolioItem();
        item.setUserId((UUID) auth.getPrincipal());
        item.setSection(section.toLowerCase());
        item.setTitle(body.getOrDefault("title", body.getOrDefault("name", "Untitled")));
        item.setSubtitle(body.get("subtitle"));
        item.setUrl(body.get("url"));
        item.setDetails(body.get("details"));
        return ResponseEntity.ok(portfolioItemRepository.save(item));
    }

    @DeleteMapping("/student/profile/{section}/{id}")
    public ResponseEntity<Map<String, Object>> deletePortfolioItem(@PathVariable String section, @PathVariable UUID id) {
        if (!portfolioItemRepository.existsById(id)) {
            throw new ResourceNotFoundException("Portfolio item not found");
        }
        portfolioItemRepository.deleteById(id);
        return ResponseEntity.ok(Map.of("deleted", true, "section", section, "id", id));
    }

    @PostMapping("/student/profile/resume")
    public ResponseEntity<Map<String, Object>> uploadResume(@RequestBody(required = false) Map<String, String> body) {
        return ResponseEntity.ok(Map.of("updated", true));
    }

    @PutMapping("/student/profile/career-preferences")
    public ResponseEntity<Map<String, Object>> updateCareerPreferences(@RequestBody Map<String, Object> body) {
        return ResponseEntity.ok(Map.of("updated", true));
    }

    private Map<String, Object> buildProfile(User user) {
        return Map.of(
                "user", authService.toSafeUserMap(user),
                "github_url", user.getGithubUrl() == null ? "" : user.getGithubUrl(),
                "linkedin_url", user.getLinkedinUrl() == null ? "" : user.getLinkedinUrl(),
                "leetcode_url", user.getLeetcodeUrl() == null ? "" : user.getLeetcodeUrl(),
                "bio", user.getBio() == null ? "" : user.getBio(),
                "submissions", submissionRepository.findByUserId(user.getId())
        );
    }
}
