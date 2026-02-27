package com.sprk.job_portal.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;

@Data
public class JobApplicationResponseDto {
//        private Long uId;
//    private Long jobId;
    private String JobName;
    private String status;
    private LocalDate applyDate;
}
