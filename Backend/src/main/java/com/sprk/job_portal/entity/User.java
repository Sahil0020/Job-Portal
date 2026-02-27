package com.sprk.job_portal.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long uId;

    private String fullName;

    @Column(unique = true)
    private String phone;

    @Column(nullable = false,unique = true)
    private String email;

    private String password;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private UserRole role;

    private String skills;
    private String Experience;

    private String fileName;
    private String filePath;

    private LocalDate createdAt;

    private LocalDate updatedAt;

    @PrePersist
    public void onCreate(){
        this.createdAt = LocalDate.now();
    }

    @PreUpdate
    public void onUpdate(){
        this.updatedAt = LocalDate.now();
    }

    @OneToMany(cascade = {CascadeType.DETACH,CascadeType.MERGE,CascadeType.PERSIST,CascadeType.REFRESH})
    private List<JobApplication> jobApplications;

}
