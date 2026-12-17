package com.example.smart_recruitment.controller;

import com.example.smart_recruitment.dto.JobRequestDTO;
import com.example.smart_recruitment.dto.JobResponseDTO;
import com.example.smart_recruitment.mapper.JobMapper;
import com.example.smart_recruitment.entity.Job;
import com.example.smart_recruitment.service.JobService;
import com.example.smart_recruitment.service.SkillMatchingService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.security.access.prepost.PreAuthorize;

@RestController
@RequestMapping("/api/jobs")
public class JobController {

    private final JobService jobService;
    private final SkillMatchingService skillMatchingService;

    // Constructor Injection
    public JobController(
            JobService jobService,
            SkillMatchingService skillMatchingService) {

        this.jobService = jobService;
        this.skillMatchingService = skillMatchingService;
    }

    // Create Job API
    @PreAuthorize("hasRole('RECRUITER')")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public JobResponseDTO createJob(
            @Valid @RequestBody JobRequestDTO dto) {

        Job job = JobMapper.toEntity(dto);

        Job savedJob = jobService.createJob(job);

        return JobMapper.toResponseDTO(savedJob);
    }

    // Get All Jobs API
    @GetMapping
    public List<JobResponseDTO> getAllJobs() {
        return jobService.getAllJobs()
                .stream()
                .map(JobMapper::toResponseDTO)
                .toList();
    }

    // Get Job By ID API
    @GetMapping("/{id}")
    public JobResponseDTO getJobById(@PathVariable Long id) {
        Job job = jobService.getJobById(id);

        return JobMapper.toResponseDTO(job);
    }

    @PreAuthorize("hasRole('RECRUITER')")
    @PutMapping("/{id}")
    public JobResponseDTO updateJob(
            @PathVariable Long id,
            @Valid @RequestBody JobRequestDTO dto) {

        Job job = JobMapper.toEntity(dto);

        Job updatedJob = jobService.updateJob(id, job);

        return JobMapper.toResponseDTO(updatedJob);
    }

    @PreAuthorize("hasRole('RECRUITER')")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteJob(@PathVariable Long id) {

        jobService.deleteJob(id);
    }

    @GetMapping("/{jobId}/match/{candidateId}")
    public double calculateJobMatch(
            @PathVariable Long jobId,
            @PathVariable Long candidateId) {

        return skillMatchingService.calculateMatchScore(
                candidateId,
                jobId
        );
    }

}
