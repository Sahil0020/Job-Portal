package com.sprk.job_portal.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class AdminApplicationDto {

    private Long aId;
    private Long uId;
    private String userName;
    private String email;

    private String status;
    private LocalDate applyDate;

    private String resumeFileName;
}
