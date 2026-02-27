package com.sprk.job_portal.service;

import com.sprk.job_portal.dto.AdminApplicationDto;
import com.sprk.job_portal.dto.JobApplicationRequestDto;
import com.sprk.job_portal.dto.JobApplicationResponseDto;
import jakarta.validation.constraints.NotNull;
import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface JobApplicationService {
    JobApplicationResponseDto applyJob(Long uId, Long jobId, @NotNull MultipartFile file)throws IOException;

    List<JobApplicationResponseDto> getapplyJob(String uIdStr);

    List<AdminApplicationDto> getapplyUsers(String jobIdStr);

    JobApplicationResponseDto rejectLeave(String aIdstr);

    JobApplicationResponseDto acceptLeave(String aIdstr);

    Resource viewuserFile(String aIdStr)throws IOException;
}
