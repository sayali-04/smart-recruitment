
package com.example.smart_recruitment.dto;

import com.example.smart_recruitment.entity.ApplicationStatus;
import java.time.LocalDateTime;

public class ApplicationResponseDTO {

    private Long id;

    private Long candidateId;
    private String candidateName;
    private String candidateEmail;

    private Long jobId;
    private String jobTitle;
    private String companyName;

    private LocalDateTime applicationDate;
    private ApplicationStatus status;

    public ApplicationResponseDTO() {
    }

    public ApplicationResponseDTO(
            Long id,
            Long candidateId,
            String candidateName,
            String candidateEmail,
            Long jobId,
            String jobTitle,
            String companyName,
            LocalDateTime applicationDate,
            ApplicationStatus status) {

        this.id = id;
        this.candidateId = candidateId;
        this.candidateName = candidateName;
        this.candidateEmail = candidateEmail;
        this.jobId = jobId;
        this.jobTitle = jobTitle;
        this.companyName = companyName;
        this.applicationDate = applicationDate;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public Long getCandidateId() {
        return candidateId;
    }

    public String getCandidateName() {
        return candidateName;
    }

    public String getCandidateEmail() {
        return candidateEmail;
    }

    public Long getJobId() {
        return jobId;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public String getCompanyName() {
        return companyName;
    }

    public LocalDateTime getApplicationDate() {
        return applicationDate;
    }

    public ApplicationStatus getStatus() {
        return status;
    }
}
