package com.example.smart_recruitment.dto;

public class RecruiterResponseDTO {

    private Long id;
    private String companyName;
    private String recruiterName;
    private String email;
    private String phone;

    public RecruiterResponseDTO() {
    }

    public RecruiterResponseDTO(
            Long id,
            String companyName,
            String recruiterName,
            String email,
            String phone) {

        this.id = id;
        this.companyName = companyName;
        this.recruiterName = recruiterName;
        this.email = email;
        this.phone = phone;
    }

    public Long getId() {
        return id;
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getRecruiterName() {
        return recruiterName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }
}