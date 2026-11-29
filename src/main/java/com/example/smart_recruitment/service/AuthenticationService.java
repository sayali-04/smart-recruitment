
package com.example.smart_recruitment.service;

import com.example.smart_recruitment.dto.LoginRequestDTO;
import com.example.smart_recruitment.dto.LoginResponseDTO;
import com.example.smart_recruitment.entity.Candidate;
import com.example.smart_recruitment.entity.Recruiter;
import com.example.smart_recruitment.repository.CandidateRepository;
import com.example.smart_recruitment.repository.RecruiterRepository;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthenticationService {

    private final CandidateRepository candidateRepository;
    private final RecruiterRepository recruiterRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthenticationService(
            CandidateRepository candidateRepository,
            RecruiterRepository recruiterRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService) {

        this.candidateRepository = candidateRepository;
        this.recruiterRepository = recruiterRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    // Login
    public LoginResponseDTO login(LoginRequestDTO loginRequest) {

        String email = loginRequest.getEmail();
        String password = loginRequest.getPassword();

        // First, check Candidate table
        Candidate candidate = candidateRepository
                .findByEmail(email)
                .orElse(null);

        if (candidate != null) {

            if (!passwordEncoder.matches(password, candidate.getPassword())) {
                throw new RuntimeException("Invalid email or password!");
            }

            String token = jwtService.generateToken(
                    candidate.getEmail(),
                    "CANDIDATE",
                    candidate.getId(),
                    candidate.getFullName()
            );

            return new LoginResponseDTO(
                    token,
                    "CANDIDATE",
                    candidate.getId(),
                    candidate.getFullName()
            );
        }

        // If not found, check Recruiter table
        Recruiter recruiter = recruiterRepository
                .findByEmail(email)
                .orElse(null);

        if (recruiter != null) {

            if (!passwordEncoder.matches(password, recruiter.getPassword())) {
                throw new RuntimeException("Invalid email or password!");
            }

            String token = jwtService.generateToken(
                    recruiter.getEmail(),
                    "RECRUITER",
                    recruiter.getId(),
                    recruiter.getRecruiterName()
            );

            return new LoginResponseDTO(
                    token,
                    "RECRUITER",
                    recruiter.getId(),
                    recruiter.getRecruiterName()
            );
        }

        throw new RuntimeException("Invalid email or password!");
    }
}
