package com.sprk.job_portal.dto;

import com.sprk.job_portal.entity.UserRole;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;

@Data
public class UserDto {

    private Long uId;
    private String fullName;

    private String phone;

    private String email;

    @Enumerated(EnumType.STRING)
    private UserRole role;

    private String skills;
    private String Experience;




}
