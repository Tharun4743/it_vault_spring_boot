package com.vsbec.itvault.controller;

import com.vsbec.itvault.entity.JobPosting;
import com.vsbec.itvault.exception.ResourceNotFoundException;
import com.vsbec.itvault.repository.JobPostingRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api")
public class IndustryController {

    private final JobPostingRepository postingRepository;

    public IndustryController(JobPostingRepository postingRepository) {
        this.postingRepository = postingRepository;
    }

    @GetMapping("/postings")
    public ResponseEntity<List<JobPosting>> listOpenPostings() {
        return ResponseEntity.ok(postingRepository.findByStatusOrderByCreatedAtDesc("OPEN"));
    }

    @GetMapping("/postings/{id}")
    public ResponseEntity<JobPosting> getPosting(@PathVariable UUID id) {
        return ResponseEntity.ok(postingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Posting not found")));
    }

    @GetMapping("/industry/postings")
    @PreAuthorize("hasAnyRole('INDUSTRY','INDUSTRY_HR','HR','SUPREME_ADMIN','HOD')")
    public ResponseEntity<List<JobPosting>> listMyPostings(Authentication auth) {
        return ResponseEntity.ok(postingRepository.findByCreatedByOrderByCreatedAtDesc((UUID) auth.getPrincipal()));
    }

    @PostMapping("/industry/postings")
    @PreAuthorize("hasAnyRole('INDUSTRY','INDUSTRY_HR','HR','SUPREME_ADMIN','HOD')")
    public ResponseEntity<JobPosting> createPosting(@RequestBody JobPosting posting, Authentication auth) {
        posting.setCreatedBy((UUID) auth.getPrincipal());
        posting.setStatus("OPEN");
        posting.setCreatedAt(Instant.now());
        return ResponseEntity.ok(postingRepository.save(posting));
    }

    @PutMapping("/industry/postings/{id}")
    @PreAuthorize("hasAnyRole('INDUSTRY','INDUSTRY_HR','HR','SUPREME_ADMIN','HOD')")
    public ResponseEntity<JobPosting> updatePosting(@PathVariable UUID id, @RequestBody JobPosting body) {
        JobPosting existing = postingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Posting not found"));
        if (body.getTitle() != null) existing.setTitle(body.getTitle());
        if (body.getCompanyName() != null) existing.setCompanyName(body.getCompanyName());
        if (body.getDescription() != null) existing.setDescription(body.getDescription());
        if (body.getLocation() != null) existing.setLocation(body.getLocation());
        if (body.getPackageCtc() != null) existing.setPackageCtc(body.getPackageCtc());
        if (body.getStatus() != null) existing.setStatus(body.getStatus());
        return ResponseEntity.ok(postingRepository.save(existing));
    }

    @DeleteMapping("/industry/postings/{id}")
    @PreAuthorize("hasAnyRole('INDUSTRY','INDUSTRY_HR','HR','SUPREME_ADMIN','HOD')")
    public ResponseEntity<Map<String, Object>> deletePosting(@PathVariable UUID id) {
        if (!postingRepository.existsById(id)) {
            throw new ResourceNotFoundException("Posting not found");
        }
        postingRepository.deleteById(id);
        return ResponseEntity.ok(Map.of("deleted", true));
    }

    @PostMapping("/industry/register")
    public ResponseEntity<Map<String, Object>> register(@RequestBody Map<String, Object> body) {
        return ResponseEntity.ok(Map.of("registered", true, "pending_approval", true));
    }

    @GetMapping("/industry/meta/options")
    public ResponseEntity<Map<String, Object>> metaOptions() {
        return ResponseEntity.ok(Map.of("industries", List.of("IT", "SaaS", "FinTech", "Core Engineering")));
    }

    @GetMapping("/industry/profile")
    public ResponseEntity<Map<String, Object>> getProfile() {
        return ResponseEntity.ok(Map.of());
    }

    @PutMapping("/industry/profile")
    public ResponseEntity<Map<String, Object>> updateProfile(@RequestBody Map<String, Object> body) {
        return ResponseEntity.ok(Map.of("updated", true));
    }

    @GetMapping({"/admin/industry/pending", "/admin/industry/list", "/admin/industry/analytics"})
    @PreAuthorize("hasAnyRole('SUPREME_ADMIN','HOD')")
    public ResponseEntity<List<Map<String, Object>>> adminIndustryList() {
        return ResponseEntity.ok(List.of());
    }

    @PostMapping("/admin/industry/approve/{userId}")
    @PreAuthorize("hasAnyRole('SUPREME_ADMIN','HOD')")
    public ResponseEntity<Map<String, Object>> approveIndustry(@PathVariable UUID userId) {
        return ResponseEntity.ok(Map.of("approved", true, "user_id", userId));
    }

    @GetMapping({"/admin/skill-demand", "/admin/placement-funnel", "/analytics/institutional-skills-heatmap"})
    @PreAuthorize("hasAnyRole('SUPREME_ADMIN','HOD')")
    public ResponseEntity<Map<String, Object>> analytics() {
        return ResponseEntity.ok(Map.of("data", List.of()));
    }

    @GetMapping({"/student/recommendations", "/student/applications", "/projects"})
    public ResponseEntity<List<Map<String, Object>>> studentLists() {
        return ResponseEntity.ok(List.of());
    }

    @GetMapping("/student/skill-gap/{postingId}")
    public ResponseEntity<Map<String, Object>> skillGap(@PathVariable UUID postingId) {
        return ResponseEntity.ok(Map.of("posting_id", postingId, "missing_skills", List.of()));
    }

    @GetMapping("/postings/{id}/match")
    public ResponseEntity<Map<String, Object>> matchPosting(@PathVariable UUID id) {
        return ResponseEntity.ok(Map.of("posting_id", id, "match_score", 0));
    }

    @PostMapping("/postings/{id}/apply")
    public ResponseEntity<Map<String, Object>> apply(@PathVariable UUID id) {
        return ResponseEntity.ok(Map.of("applied", true, "posting_id", id));
    }

    @DeleteMapping("/student/applications/{id}")
    public ResponseEntity<Map<String, Object>> withdrawApplication(@PathVariable UUID id) {
        return ResponseEntity.ok(Map.of("withdrawn", true, "id", id));
    }

    @GetMapping({"/industry/postings/{id}/ranking", "/industry/postings/{id}/applications"})
    @PreAuthorize("hasAnyRole('INDUSTRY','INDUSTRY_HR','HR','SUPREME_ADMIN','HOD')")
    public ResponseEntity<List<Map<String, Object>>> postingApplications(@PathVariable UUID id) {
        return ResponseEntity.ok(List.of());
    }

    @PutMapping({"/industry/applications/{id}/status", "/industry/applications/{id}/interview", "/industry/applications/{id}/complete"})
    @PreAuthorize("hasAnyRole('INDUSTRY','INDUSTRY_HR','HR','SUPREME_ADMIN','HOD')")
    public ResponseEntity<Map<String, Object>> updateApplication(@PathVariable UUID id, @RequestBody(required = false) Map<String, Object> body) {
        return ResponseEntity.ok(Map.of("updated", true, "id", id));
    }

    @GetMapping({"/industry/reports-preview/{reportType}", "/industry/reports/{reportType}", "/industry/reports-logs"})
    @PreAuthorize("hasAnyRole('INDUSTRY','INDUSTRY_HR','HR','SUPREME_ADMIN','HOD')")
    public ResponseEntity<Map<String, Object>> reports() {
        return ResponseEntity.ok(Map.of("rows", List.of()));
    }

    @PostMapping({"/industry/projects", "/projects/{id}/join"})
    public ResponseEntity<Map<String, Object>> projectAction(@RequestBody(required = false) Map<String, Object> body) {
        return ResponseEntity.ok(Map.of("ok", true));
    }
}
