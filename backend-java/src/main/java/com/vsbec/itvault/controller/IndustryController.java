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
}
