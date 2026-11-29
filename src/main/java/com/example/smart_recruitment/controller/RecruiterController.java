package com.example.smart_recruitment.controller;

import com.example.smart_recruitment.dto.RecruiterRequestDTO;
import com.example.smart_recruitment.dto.RecruiterResponseDTO;
import com.example.smart_recruitment.entity.Recruiter;
import com.example.smart_recruitment.mapper.RecruiterMapper;
import com.example.smart_recruitment.service.RecruiterService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/recruiters")
public class RecruiterController {

    private final RecruiterService recruiterService;

    // Constructor Injection
    public RecruiterController(RecruiterService recruiterService) {
        this.recruiterService = recruiterService;
    }

    // Register Recruiter API
    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public RecruiterResponseDTO registerRecruiter(
            @Valid @RequestBody RecruiterRequestDTO dto) {

        Recruiter recruiter = RecruiterMapper.toEntity(dto);

        Recruiter savedRecruiter =
                recruiterService.registerRecruiter(recruiter);

        return RecruiterMapper.toResponseDTO(savedRecruiter);
    }
}