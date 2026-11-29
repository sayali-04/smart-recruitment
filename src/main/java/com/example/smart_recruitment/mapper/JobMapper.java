package com.example.smart_recruitment.mapper;

import com.example.smart_recruitment.dto.JobRequestDTO;
import com.example.smart_recruitment.dto.JobResponseDTO;
import com.example.smart_recruitment.entity.Job;

public class JobMapper {

    public static Job toEntity(JobRequestDTO dto) {

        Job job = new Job();

        job.setJobTitle(dto.getJobTitle());
        job.setCompanyName(dto.getCompanyName());
        job.setLocation(dto.getLocation());
        job.setJobDescription(dto.getJobDescription());
        job.setRequiredSkills(dto.getRequiredSkills());
        job.setSalary(dto.getSalary());

        return job;
    }

    public static JobResponseDTO toResponseDTO(Job job) {

        return new JobResponseDTO(
                job.getId(),
                job.getJobTitle(),
                job.getCompanyName(),
                job.getLocation(),
                job.getJobDescription(),
                job.getRequiredSkills(),
                job.getSalary()
        );
    }
}