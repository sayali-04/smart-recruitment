package com.example.smart_recruitment.mapper;

import com.example.smart_recruitment.dto.RecruiterRequestDTO;
import com.example.smart_recruitment.dto.RecruiterResponseDTO;
import com.example.smart_recruitment.entity.Recruiter;

public class RecruiterMapper {

    public static Recruiter toEntity(RecruiterRequestDTO dto) {

        Recruiter recruiter = new Recruiter();

        recruiter.setCompanyName(dto.getCompanyName());
        recruiter.setRecruiterName(dto.getRecruiterName());
        recruiter.setEmail(dto.getEmail());
        recruiter.setPhone(dto.getPhone());
        recruiter.setPassword(dto.getPassword());

        return recruiter;
    }

    public static RecruiterResponseDTO toResponseDTO(Recruiter recruiter) {

        return new RecruiterResponseDTO(
                recruiter.getId(),
                recruiter.getCompanyName(),
                recruiter.getRecruiterName(),
                recruiter.getEmail(),
                recruiter.getPhone()
        );
    }
}