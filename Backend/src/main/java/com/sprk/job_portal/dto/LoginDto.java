package com.sprk.job_portal.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoginDto {

    @NotBlank(message = "Email cannot be empty")
    private String email;

    @NotBlank(message = "password cannot be empty")
    private String password;
}
