package com.sprk.job_portal.service;

import com.sprk.job_portal.dto.JobDto;

import java.util.List;

public interface JobService {
    JobDto addJob(JobDto jobDto);

    List<JobDto> getallJob();

    JobDto deleteJob(String jobStr);
}
