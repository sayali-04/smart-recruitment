
package com.example.smart_recruitment.controller;

import com.example.smart_recruitment.dto.CandidateRequestDTO;
import com.example.smart_recruitment.dto.CandidateResponseDTO;
import com.example.smart_recruitment.entity.Candidate;
import com.example.smart_recruitment.mapper.CandidateMapper;
import com.example.smart_recruitment.service.CandidateService;
import com.example.smart_recruitment.dto.CandidateResponseDTO;
import com.example.smart_recruitment.mapper.CandidateMapper;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/candidates")
public class CandidateController {

    private final CandidateService candidateService;

    // Constructor Injection
    public CandidateController(CandidateService candidateService) {
        this.candidateService = candidateService;
    }

    // Register Candidate API using DTO
    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public CandidateResponseDTO registerCandidate(
            @Valid @RequestBody CandidateRequestDTO dto) {

        Candidate candidate = CandidateMapper.toEntity(dto);

        Candidate savedCandidate =
                candidateService.registerCandidate(candidate);

        return CandidateMapper.toResponseDTO(savedCandidate);
    }

    // Get All Candidates API
    @GetMapping
    public List<CandidateResponseDTO> getAllCandidates() {
        return candidateService.getAllCandidates()
                .stream()
                .map(CandidateMapper::toResponseDTO)
                .toList();
    }

    // Get Candidate By ID API
    @GetMapping("/{id}")
    public ResponseEntity<CandidateResponseDTO> getCandidateById(@PathVariable Long id) {
        return candidateService.getCandidateById(id)
                .map(CandidateMapper::toResponseDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Update Candidate API
    @PutMapping("/{id}")
    public CandidateResponseDTO updateCandidate(
            @PathVariable Long id,
            @Valid @RequestBody CandidateRequestDTO dto) {

        Candidate candidate = CandidateMapper.toEntity(dto);

        Candidate updatedCandidate =
                candidateService.updateCandidate(id, candidate);

        return CandidateMapper.toResponseDTO(updatedCandidate);
    }

    // Delete Candidate API

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCandidate(@PathVariable Long id) {
        candidateService.deleteCandidate(id);
    }
}
