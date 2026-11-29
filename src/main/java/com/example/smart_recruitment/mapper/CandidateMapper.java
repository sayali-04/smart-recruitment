
package com.example.smart_recruitment.mapper;

import com.example.smart_recruitment.dto.CandidateRequestDTO;
import com.example.smart_recruitment.dto.CandidateResponseDTO;
import com.example.smart_recruitment.entity.Candidate;

public class CandidateMapper {

    // Convert Request DTO into Candidate Entity
    public static Candidate toEntity(CandidateRequestDTO dto) {

        Candidate candidate = new Candidate();

        candidate.setFullName(dto.getFullName());
        candidate.setEmail(dto.getEmail());
        candidate.setPhone(dto.getPhone());
        candidate.setLocation(dto.getLocation());
        candidate.setSkills(dto.getSkills());
        candidate.setPassword(dto.getPassword());

        return candidate;
    }

    // Convert Candidate Entity into Response DTO
    public static CandidateResponseDTO toResponseDTO(Candidate candidate) {

        return new CandidateResponseDTO(
                candidate.getId(),
                candidate.getFullName(),
                candidate.getEmail(),
                candidate.getPhone(),
                candidate.getLocation(),
                candidate.getSkills()
        );
    }
}
