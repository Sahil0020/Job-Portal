package com.sprk.job_portal.service.impl;

import com.sprk.job_portal.constant.UserConstant;
import com.sprk.job_portal.dto.JobDto;
import com.sprk.job_portal.entity.Job;
import com.sprk.job_portal.exception.InvalidInputException;
import com.sprk.job_portal.exception.JobNotFoundException;
import com.sprk.job_portal.mapper.JobMapper;
import com.sprk.job_portal.repository.JobRepository;
import com.sprk.job_portal.service.JobService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.regex.Pattern;

@Service
@RequiredArgsConstructor
public class JobServiceImpl implements JobService {
    private final JobMapper jobMapper;
    private final JobRepository jobRepository;
    @Override
    public JobDto addJob(JobDto jobDto) {
        Job savejob=jobMapper.mapDtotoEntity(jobDto);
        Job save = jobRepository.save(savejob);
        return jobMapper.mapEntityToDto(save);
    }

    @Override
    public List<JobDto> getallJob() {
        List<Job> jobs=jobRepository.findAll();
        List<JobDto> jobDtos=jobs.stream()
                .map(job->jobMapper.mapEntityToDto(job))
                .toList();
        return jobDtos;
    }

    @Override
    public JobDto deleteJob(String jobStr) {
        if (!Pattern.matches("^\\d+$",jobStr)){
            throw new InvalidInputException(HttpStatus.valueOf(UserConstant.BAD_REQUEST_STATUS),UserConstant.JOB_ID_INVALID);
        }
        Long jobid=Long.parseLong(jobStr);
        Job existsJob=jobRepository.findById(jobid).orElseThrow(()-> new JobNotFoundException(HttpStatus.valueOf(UserConstant.BAD_REQUEST_STATUS),UserConstant.JOB_NOT_FOUND));
        jobRepository.delete(existsJob);
        return jobMapper.mapEntityToDto(existsJob);
    }
}
