package com.sprk.job_portal.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Entity
@Data
public class JobApplication {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long aId;

    @ManyToOne
    @JoinColumn(name = "Job_Id",nullable = false)
    private Job job;

    @ManyToOne
    @JoinColumn(name = "user_Id",nullable = false)
    private User candidate;

    private String fileName;
    private String filePath;

    private LocalDate applyDate;
    @PrePersist
    public void onCreate(){
        this.applyDate = LocalDate.now();
    }
    @Enumerated(EnumType.STRING)
    private ApplicationStatus status;

    @OneToMany(cascade = CascadeType.ALL)
    private List<JobApplication> jobApplications;
}
