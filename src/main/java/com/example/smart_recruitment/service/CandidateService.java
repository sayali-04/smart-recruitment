
package com.example.smart_recruitment.service;

import com.example.smart_recruitment.entity.Candidate;
import com.example.smart_recruitment.exception.DuplicateEmailException;
import com.example.smart_recruitment.repository.CandidateRepository;
import com.example.smart_recruitment.repository.RecruiterRepository;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;
import java.util.Optional;

@Service
public class CandidateService {

    private final CandidateRepository candidateRepository;
    private final RecruiterRepository recruiterRepository;
    private final PasswordEncoder passwordEncoder;

    public CandidateService(
            CandidateRepository candidateRepository,
            RecruiterRepository recruiterRepository,
            PasswordEncoder passwordEncoder) {

        this.candidateRepository = candidateRepository;
        this.recruiterRepository = recruiterRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Get All Candidates
    public List<Candidate> getAllCandidates() {
        return candidateRepository.findAll();
    }

    // Get Candidate By ID
    public Optional<Candidate> getCandidateById(Long id) {
        return candidateRepository.findById(id);
    }

    // Delete Candidate
    public void deleteCandidate(Long id) {

        Candidate candidate = candidateRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Candidate not found with ID: " + id));

        candidateRepository.delete(candidate);
    }

    // Update Candidate
    public Candidate updateCandidate(Long id, Candidate updatedCandidate) {

        Candidate existingCandidate = candidateRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Candidate not found with ID: " + id));

        // Check whether the email belongs to another candidate
        if (!existingCandidate.getEmail().equals(updatedCandidate.getEmail())
                && candidateRepository.existsByEmail(updatedCandidate.getEmail())) {

            throw new DuplicateEmailException("Email already registered!");
        }

        existingCandidate.setFullName(updatedCandidate.getFullName());
        existingCandidate.setEmail(updatedCandidate.getEmail());
        existingCandidate.setPhone(updatedCandidate.getPhone());
        existingCandidate.setLocation(updatedCandidate.getLocation());
        existingCandidate.setSkills(updatedCandidate.getSkills());

        return candidateRepository.save(existingCandidate);
    }

    // Register Candidate
    public Candidate registerCandidate(Candidate candidate) {

        if (candidateRepository.existsByEmail(candidate.getEmail())
                || recruiterRepository.existsByEmail(candidate.getEmail())) {

            throw new DuplicateEmailException(
                    "Email already registered!"
            );
        }

        String hashedPassword =
                passwordEncoder.encode(candidate.getPassword());

        candidate.setPassword(hashedPassword);

        return candidateRepository.save(candidate);
    }
}
