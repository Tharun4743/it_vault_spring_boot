package com.vsbec.itvault.service;

import com.vsbec.itvault.entity.JobPosting;
import com.vsbec.itvault.repository.JobApplicationRepository;
import com.vsbec.itvault.repository.JobPostingRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class HrReportServiceTest {

    @Mock private JobPostingRepository postingRepository;
    @Mock private JobApplicationRepository applicationRepository;
    @InjectMocks private HrReportService service;

    @Test
    void generatePostingsCsvIncludesHeaderAndRow() {
        JobPosting p = new JobPosting();
        p.setId(UUID.randomUUID());
        p.setTitle("Java Backend Intern");
        p.setCompanyName("VSBEC Partner");
        p.setStatus("OPEN");
        when(postingRepository.findAll()).thenReturn(List.of(p));

        String csv = service.generatePostingsCsv();
        assertTrue(csv.startsWith("id,title,company_name,location,package_ctc,status\n"));
        assertTrue(csv.contains("Java Backend Intern"));
    }
}
