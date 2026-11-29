
package com.example.smart_recruitment.service;

import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;
import com.example.smart_recruitment.repository.CandidateRepository;
import com.example.smart_recruitment.repository.JobRepository;
import com.example.smart_recruitment.entity.Candidate;
import com.example.smart_recruitment.entity.Job;
@Service
public class SkillMatchingService {

    private final CandidateRepository candidateRepository;
    private final JobRepository jobRepository;

    public SkillMatchingService(CandidateRepository candidateRepository, JobRepository jobRepository) {
        this.candidateRepository = candidateRepository;
        this.jobRepository = jobRepository;
    }

    // Converts comma-separated skills into a Set
    private Set<String> convertToSkillSet(String skills) {

        if (skills == null || skills.isBlank()) {
            return new HashSet<>();
        }

        return Arrays.stream(skills.split(","))
                .map(String::trim)
                .map(String::toLowerCase)
                .filter(skill -> !skill.isEmpty())
                .collect(Collectors.toSet());
    }

    public double calculateMatchScore(
            String candidateSkills,
            String requiredSkills) {

        Set<String> candidateSkillSet =
                convertToSkillSet(candidateSkills);

        Set<String> requiredSkillSet =
                convertToSkillSet(requiredSkills);

        if (requiredSkillSet.isEmpty()) {
            return 0.0;
        }

        long matchedSkills = requiredSkillSet.stream()
                .filter(candidateSkillSet::contains)
                .count();

        return (matchedSkills * 100.0) / requiredSkillSet.size();
    }

    public double calculateMatchScore(Long candidateId, Long jobId) {

        // Fetch candidate from database
        Candidate candidate = candidateRepository.findById(candidateId)
                .orElseThrow(() -> new RuntimeException("Candidate not found"));

        // Fetch job from database
        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));

        // Calculate matching percentage
        return calculateMatchScore(
                candidate.getSkills(),
                job.getRequiredSkills()
        );
    }
}
