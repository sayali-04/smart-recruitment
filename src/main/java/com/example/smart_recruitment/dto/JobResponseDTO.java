package com.example.smart_recruitment.dto;

public class JobResponseDTO {

    private Long id;
    private String jobTitle;
    private String companyName;
    private String location;
    private String jobDescription;
    private String requiredSkills;
    private Double salary;

    public JobResponseDTO() {
    }

    public JobResponseDTO(
            Long id,
            String jobTitle,
            String companyName,
            String location,
            String jobDescription,
            String requiredSkills,
            Double salary) {

        this.id = id;
        this.jobTitle = jobTitle;
        this.companyName = companyName;
        this.location = location;
        this.jobDescription = jobDescription;
        this.requiredSkills = requiredSkills;
        this.salary = salary;
    }

    public Long getId() {
        return id;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getLocation() {
        return location;
    }

    public String getJobDescription() {
        return jobDescription;
    }

    public String getRequiredSkills() {
        return requiredSkills;
    }

    public Double getSalary() {
        return salary;
    }
}