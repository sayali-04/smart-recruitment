
package com.example.smart_recruitment.service;

import com.example.smart_recruitment.entity.*;
import com.example.smart_recruitment.exception.ApplicationNotFoundException;
import com.example.smart_recruitment.exception.DuplicateApplicationException;
import com.example.smart_recruitment.exception.CandidateNotFoundException;
import com.example.smart_recruitment.exception.JobNotFoundException;
import com.example.smart_recruitment.repository.ApplicationRepository;
import com.example.smart_recruitment.repository.CandidateRepository;
import com.example.smart_recruitment.repository.JobRepository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.context.SecurityContextHolder;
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

    // Get logged-in user's email
    private String getLoggedInEmail() {
        return SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();
    }

    // Check candidate ownership
    private void checkCandidateOwnership(Candidate candidate) {
        if (!candidate.getEmail().equals(getLoggedInEmail())) {
            throw new AccessDeniedException(
                    "You are not allowed to access this candidate's applications");
        }
    }

    // Check recruiter ownership of a job
    private void checkJobOwnership(Job job) {
        if (job.getRecruiter() == null ||
                !job.getRecruiter().getEmail().equals(getLoggedInEmail())) {
            throw new AccessDeniedException(
                    "You are not allowed to access applications for this job");
        }
    }

    public Application applyForJob(Long candidateId, Long jobId) {

        Candidate candidate = candidateRepository.findById(candidateId)
                .orElseThrow(() -> new CandidateNotFoundException(
                        "Candidate not found with ID: " + candidateId));

        checkCandidateOwnership(candidate);

        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new JobNotFoundException(
                        "Job not found with ID: " + jobId));

        boolean alreadyApplied =
                applicationRepository.existsByCandidate_IdAndJob_Id(
                        candidateId, jobId);

        if (alreadyApplied) {
            throw new DuplicateApplicationException(
                    "You have already applied for this job!");
        }

        Application application = new Application();
        application.setCandidate(candidate);
        application.setJob(job);
        application.setApplicationDate(LocalDateTime.now());
        application.setStatus(ApplicationStatus.APPLIED);

        return applicationRepository.save(application);
    }

    public List<Application> getApplicationsByCandidate(Long candidateId) {

        Candidate candidate = candidateRepository.findById(candidateId)
                .orElseThrow(() -> new CandidateNotFoundException(
                        "Candidate not found with ID: " + candidateId));

        checkCandidateOwnership(candidate);

        return applicationRepository.findByCandidate_Id(candidateId);
    }

    public List<Application> getApplicationsByJob(Long jobId) {

        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new JobNotFoundException(
                        "Job not found with ID: " + jobId));

        checkJobOwnership(job);

        return applicationRepository.findByJob_Id(jobId);
    }

    public Application updateApplicationStatus(
            Long applicationId, ApplicationStatus status) {

        Application application = applicationRepository.findById(applicationId)
                .orElseThrow(() -> new ApplicationNotFoundException(
                        "Application not found with ID: " + applicationId));

        checkJobOwnership(application.getJob());

        application.setStatus(status);

        return applicationRepository.save(application);
    }

    public List<Application> getAllApplications() {

        String email = getLoggedInEmail();

        return applicationRepository.findAll()
                .stream()
                .filter(application ->
                        application.getJob().getRecruiter() != null &&
                                application.getJob().getRecruiter()
                                        .getEmail().equals(email))
                .toList();
    }
}
