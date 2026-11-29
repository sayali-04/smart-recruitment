
package com.example.smart_recruitment.dto;

public class CandidateResponseDTO {

    private Long id;
    private String fullName;
    private String email;
    private String phone;
    private String location;
    private String skills;

    public CandidateResponseDTO() {
    }

    public CandidateResponseDTO(
            Long id,
            String fullName,
            String email,
            String phone,
            String location,
            String skills) {

        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
        this.location = location;
        this.skills = skills;
    }

    public Long getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getLocation() {
        return location;
    }

    public String getSkills() {
        return skills;
    }
}
