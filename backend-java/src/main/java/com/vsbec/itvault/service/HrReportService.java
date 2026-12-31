package com.vsbec.itvault.service;

import com.vsbec.itvault.entity.JobApplication;
import com.vsbec.itvault.entity.JobPosting;
import com.vsbec.itvault.repository.JobApplicationRepository;
import com.vsbec.itvault.repository.JobPostingRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class HrReportService {

    private final JobPostingRepository postingRepository;
    private final JobApplicationRepository applicationRepository;

    public HrReportService(JobPostingRepository postingRepository,
                           JobApplicationRepository applicationRepository) {
        this.postingRepository = postingRepository;
        this.applicationRepository = applicationRepository;
    }

    public String generatePostingsCsv() {
        StringBuilder csv = new StringBuilder("id,title,company_name,location,package_ctc,status\n");
        List<JobPosting> postings = postingRepository.findAll();
        for (JobPosting p : postings) {
            csv.append(p.getId()).append(",")
               .append(escape(p.getTitle())).append(",")
               .append(escape(p.getCompanyName())).append(",")
               .append(escape(p.getLocation())).append(",")
               .append(escape(p.getPackageCtc())).append(",")
               .append(escape(p.getStatus())).append("\n");
        }
        return csv.toString();
    }

    public String generateApplicationsCsv(UUID postingId) {
        StringBuilder csv = new StringBuilder("id,posting_id,student_id,status,interview_notes\n");
        List<JobApplication> apps = applicationRepository.findByPostingIdOrderByCreatedAtDesc(postingId);
        for (JobApplication a : apps) {
            csv.append(a.getId()).append(",")
               .append(a.getPostingId()).append(",")
               .append(a.getStudentId()).append(",")
               .append(escape(a.getStatus())).append(",")
               .append(escape(a.getInterviewNotes())).append("\n");
        }
        return csv.toString();
    }

    private String escape(String value) {
        if (value == null) return "";
        String cleaned = value.replace("\"", "\"\"");
        return "\"" + cleaned + "\"";
    }
}
