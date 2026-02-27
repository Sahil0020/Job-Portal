package com.sprk.job_portal.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

@Data
public class JobApplicationRequestDto {
    private MultipartFile file;
    private Long uId;
    private Long jobId;
}
