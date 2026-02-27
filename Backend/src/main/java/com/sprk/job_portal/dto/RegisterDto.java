package com.sprk.job_portal.dto;

import com.sprk.job_portal.entity.UserRole;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class RegisterDto {

    private Long uId;
    @NotBlank(message = "Name cannot be empty")
    private String fullName;

    @NotBlank(message = "Email cannot be empty")
    private String email;

    @NotBlank(message = "Password cannot be empty")
    private String password;

    @NotNull
    private UserRole role;

}
