
package com.example.smart_recruitment.controller;

import com.example.smart_recruitment.dto.ApplicationResponseDTO;
import com.example.smart_recruitment.mapper.ApplicationMapper;
import com.example.smart_recruitment.entity.Application;
import com.example.smart_recruitment.entity.ApplicationStatus;
import com.example.smart_recruitment.service.ApplicationService;

import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/applications")
public class ApplicationController {

    private final ApplicationService applicationService;

    public ApplicationController(ApplicationService applicationService) {
        this.applicationService = applicationService;
    }

    @PreAuthorize("hasRole('CANDIDATE')")
    @PostMapping("/candidate/{candidateId}/job/{jobId}")
    @ResponseStatus(HttpStatus.CREATED)
    public ApplicationResponseDTO applyForJob(
            @PathVariable Long candidateId,
            @PathVariable Long jobId) {

        Application application =
                applicationService.applyForJob(candidateId, jobId);

        return ApplicationMapper.toResponseDTO(application);
    }

    @PreAuthorize("hasRole('CANDIDATE')")
    @GetMapping("/candidate/{candidateId}")
    public List<ApplicationResponseDTO> getApplicationsByCandidate(
            @PathVariable Long candidateId) {

        return applicationService.getApplicationsByCandidate(candidateId)
                .stream()
                .map(ApplicationMapper::toResponseDTO)
                .toList();
    }

    @PreAuthorize("hasRole('RECRUITER')")
    @GetMapping("/job/{jobId}")
    public List<ApplicationResponseDTO> getApplicationsByJob(
            @PathVariable Long jobId) {

        return applicationService.getApplicationsByJob(jobId)
                .stream()
                .map(ApplicationMapper::toResponseDTO)
                .toList();
    }

    @PreAuthorize("hasRole('RECRUITER')")
    @PutMapping("/{applicationId}/status")
    public ApplicationResponseDTO updateApplicationStatus(
            @PathVariable Long applicationId,
            @RequestParam ApplicationStatus status) {

        Application application =
                applicationService.updateApplicationStatus(
                        applicationId, status);

        return ApplicationMapper.toResponseDTO(application);
    }


    @PreAuthorize("hasRole('RECRUITER')")
    @GetMapping
    public List<ApplicationResponseDTO> getAllApplications() {
        return applicationService.getAllApplications()
                .stream()
                .map(ApplicationMapper::toResponseDTO)
                .toList();
    }
}
