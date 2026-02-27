package com.sprk.job_portal.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class Job {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long jobId;

    @Column(nullable = false)
    private String jobTitle;

    private String jobDescription;

    @Column(nullable = false)
    private String companyName;

    @Column(nullable = false)
    private String location;

    private JobType jobType;

    private ExperienceLevel experienceLevel;

    @Column(nullable = false)
    private String skills;

    private String salaryRange;

    private LocalDate postedDate;
    @PrePersist
    public void onCreate(){
        this.postedDate = LocalDate.now();
    }
}
