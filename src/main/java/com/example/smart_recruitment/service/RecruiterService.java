
package com.example.smart_recruitment.service;

import com.example.smart_recruitment.entity.Recruiter;
import com.example.smart_recruitment.repository.RecruiterRepository;
import com.example.smart_recruitment.repository.CandidateRepository;
import com.example.smart_recruitment.exception.DuplicateEmailException;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;

@Service
public class RecruiterService {

    private final RecruiterRepository recruiterRepository;
    private final CandidateRepository candidateRepository;
    private final PasswordEncoder passwordEncoder;

    // Constructor Injection
    public RecruiterService(
            RecruiterRepository recruiterRepository,
            CandidateRepository candidateRepository,
            PasswordEncoder passwordEncoder) {

        this.recruiterRepository = recruiterRepository;
        this.candidateRepository = candidateRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Register Recruiter
    public Recruiter registerRecruiter(Recruiter recruiter) {

        // Check both Candidate and Recruiter tables
        if (recruiterRepository.existsByEmail(recruiter.getEmail())
                || candidateRepository.existsByEmail(recruiter.getEmail())) {

            throw new DuplicateEmailException(
                    "Email already registered!"
            );
        }

        // Hash password before saving
        String hashedPassword =
                passwordEncoder.encode(recruiter.getPassword());

        recruiter.setPassword(hashedPassword);

        return recruiterRepository.save(recruiter);
    }
}
