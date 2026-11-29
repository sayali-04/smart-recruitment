
package com.example.smart_recruitment.mapper;

import com.example.smart_recruitment.dto.ApplicationResponseDTO;
import com.example.smart_recruitment.entity.Application;

public class ApplicationMapper {

    public static ApplicationResponseDTO toResponseDTO(
            Application application) {

        return new ApplicationResponseDTO(
                application.getId(),

                application.getCandidate().getId(),
                application.getCandidate().getFullName(),
                application.getCandidate().getEmail(),

                application.getJob().getId(),
                application.getJob().getJobTitle(),
                application.getJob().getCompanyName(),

                application.getApplicationDate(),
                application.getStatus()
        );
    }
}
