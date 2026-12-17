
package com.example.smart_recruitment.service;

import com.example.smart_recruitment.entity.Job;
import com.example.smart_recruitment.entity.Recruiter;
import com.example.smart_recruitment.repository.JobRepository;
import com.example.smart_recruitment.repository.RecruiterRepository;

import org.springframework.stereotype.Service;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.List;
import org.springframework.security.access.AccessDeniedException;

@Service
public class JobService {

    private final JobRepository jobRepository;
    private final RecruiterRepository recruiterRepository;

    // Constructor Injection
    public JobService(
            JobRepository jobRepository,
            RecruiterRepository recruiterRepository) {

        this.jobRepository = jobRepository;
        this.recruiterRepository = recruiterRepository;
    }

    // Create Job
    public Job createJob(Job job) {

        // Get logged-in recruiter's email from JWT authentication
        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        // Find recruiter in database
        Recruiter recruiter = recruiterRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("Recruiter not found"));

        // Assign recruiter to job
        job.setRecruiter(recruiter);

        return jobRepository.save(job);
    }

    // Get All Jobs
    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }

    // Get Job By ID
    public Job getJobById(Long id) {
        return jobRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Job not found with ID: " + id));
    }

    // Update Job
    public Job updateJob(Long id, Job updatedJob) {

        Job existingJob = jobRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Job not found with ID: " + id));
        checkJobOwnership(existingJob);

        existingJob.setJobTitle(updatedJob.getJobTitle());
        existingJob.setCompanyName(updatedJob.getCompanyName());
        existingJob.setLocation(updatedJob.getLocation());
        existingJob.setJobDescription(updatedJob.getJobDescription());
        existingJob.setRequiredSkills(updatedJob.getRequiredSkills());
        existingJob.setSalary(updatedJob.getSalary());

        return jobRepository.save(existingJob);
    }

    // Delete Job
    public void deleteJob(Long id) {

        Job job = jobRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Job not found with ID: " + id));
        checkJobOwnership(job);

        jobRepository.delete(job);
    }

    private void checkJobOwnership(Job job) {

        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        if (job.getRecruiter() == null ||
                !job.getRecruiter().getEmail().equals(email)) {

            throw new AccessDeniedException(
                    "You are not allowed to modify this job");
        }
    }
}
