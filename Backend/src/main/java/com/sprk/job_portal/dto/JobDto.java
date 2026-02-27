package com.sprk.job_portal.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.sprk.job_portal.entity.ExperienceLevel;
import com.sprk.job_portal.entity.JobType;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDate;

@Data
public class JobDto {
    private Long jobId;

    @NotBlank(message = "Job title cannot be empty")
    private String jobTitle;

    private String jobDescription;

    @NotBlank(message = "Company name cannot be empty")
    private String companyName;


    @NotBlank(message = "Location cannot be empty")
    private String location;

    @Enumerated(EnumType.STRING)
    private JobType jobType;

    @Enumerated(EnumType.STRING)
    private ExperienceLevel experienceLevel;


    @NotBlank(message = "Skills cannot be empty")
    private String skills;

    private String salaryRange;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private LocalDate postedDate;



}
