
package com.example.smart_recruitment.service;

import com.example.smart_recruitment.entity.*;
import com.example.smart_recruitment.exception.ApplicationNotFoundException;
import com.example.smart_recruitment.exception.DuplicateApplicationException;
import com.example.smart_recruitment.repository.ApplicationRepository;
import com.example.smart_recruitment.repository.CandidateRepository;
import com.example.smart_recruitment.repository.JobRepository;
import com.example.smart_recruitment.exception.CandidateNotFoundException;
import com.example.smart_recruitment.exception.JobNotFoundException;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class ApplicationService {

    private final ApplicationRepository applicationRepository;
    private final CandidateRepository candidateRepository;
    private final JobRepository jobRepository;

    public ApplicationService(
            ApplicationRepository applicationRepository,
            CandidateRepository candidateRepository,
            JobRepository jobRepository) {

        this.applicationRepository = applicationRepository;
        this.candidateRepository = candidateRepository;
        this.jobRepository = jobRepository;
    }

    public Application applyForJob(Long candidateId, Long jobId) {

        // Check whether candidate exists
        Candidate candidate = candidateRepository.findById(candidateId)
                .orElseThrow(() -> new RuntimeException("Candidate not found"));

        // Check whether job exists
        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));

        // Check for duplicate application
        boolean alreadyApplied =
                applicationRepository.existsByCandidate_IdAndJob_Id(
                        candidateId, jobId);

        if (alreadyApplied) {
            throw new DuplicateApplicationException(
                    "You have already applied for this job!");
        }

        // Create new application
        Application application = new Application();

        application.setCandidate(candidate);
        application.setJob(job);
        application.setApplicationDate(LocalDateTime.now());
        application.setStatus(ApplicationStatus.valueOf("APPLIED"));

        // Save application
        return applicationRepository.save(application);
    }

    public List<Application> getApplicationsByCandidate(Long candidateId) {

        candidateRepository.findById(candidateId)
                .orElseThrow(() -> new CandidateNotFoundException(
                        "Candidate not found with ID: " + candidateId));

        return applicationRepository.findByCandidate_Id(candidateId);
    }

    public List<Application> getApplicationsByJob(Long jobId) {

        jobRepository.findById(jobId)
                .orElseThrow(() -> new JobNotFoundException(
                        "Job not found with ID: " + jobId));

        return applicationRepository.findByJob_Id(jobId);
    }

    public Application updateApplicationStatus(
            Long applicationId, ApplicationStatus status) {

        Application application = applicationRepository.findById(applicationId)
                .orElseThrow(() -> new ApplicationNotFoundException(
                        "Application not found with ID: " + applicationId));

        application.setStatus(status);

        return applicationRepository.save(application);
    }
    public List<Application> getAllApplications() {
        return applicationRepository.findAll();
    }
}
