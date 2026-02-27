package com.sprk.job_portal.service.impl;

import com.sprk.job_portal.constant.UserConstant;
import com.sprk.job_portal.dto.AdminApplicationDto;
import com.sprk.job_portal.dto.JobApplicationRequestDto;
import com.sprk.job_portal.dto.JobApplicationResponseDto;
import com.sprk.job_portal.entity.ApplicationStatus;
import com.sprk.job_portal.entity.Job;
import com.sprk.job_portal.entity.JobApplication;
import com.sprk.job_portal.entity.User;
import com.sprk.job_portal.exception.JobApplicationIdNotFoundException;
import com.sprk.job_portal.exception.JobNotFoundException;
import com.sprk.job_portal.exception.UserNotFoundException;
import com.sprk.job_portal.mapper.JobApplicationMapper;
import com.sprk.job_portal.repository.JobApplicationRepository;
import com.sprk.job_portal.repository.JobRepository;
import com.sprk.job_portal.repository.UserRepository;
import com.sprk.job_portal.service.JobApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.List;
import java.util.regex.Pattern;

@Service
@RequiredArgsConstructor
public class JobApplicationImpl implements JobApplicationService {
    private final UserRepository userRepository;
    private final JobRepository jobRepository;
    private final JobApplicationRepository jobApplicationRepository;
    private final JobApplicationMapper mapper;
    @Value("${file.upload-dir}")
    private String uploadDirectory;
    @Override
    public JobApplicationResponseDto applyJob(Long uId, Long jobId, MultipartFile file)throws IOException {
        Job job=jobRepository.findById(jobId).orElseThrow(()->new JobNotFoundException(HttpStatus.valueOf(UserConstant.BAD_REQUEST_STATUS),UserConstant.JOB_NOT_FOUND));
        User user=userRepository.findById(uId).orElseThrow(()->new UserNotFoundException(HttpStatus.valueOf(UserConstant.BAD_REQUEST_STATUS),UserConstant.USER_NOT_FOUND));
        JobApplication jobApplication=new JobApplication();
        jobApplication.setFileName(file.getOriginalFilename());
        jobApplication.setFilePath(uploadDirectory+"/"+file.getOriginalFilename());
        File dir=new File(uploadDirectory);
        File destination=new File(dir,file.getOriginalFilename());
        file.transferTo(destination);
        jobApplication.setJob(job);
        jobApplication.setCandidate(user);
        jobApplication.setStatus(ApplicationStatus.APPLIED);
        jobApplication.setApplyDate(LocalDate.now());
        jobApplicationRepository.save(jobApplication);

        JobApplicationResponseDto responseDto=new JobApplicationResponseDto();
        responseDto.setApplyDate(LocalDate.now());
        responseDto.setJobName(job.getJobTitle());
        responseDto.setStatus(jobApplication.getStatus().name());
        return responseDto;
    }

    @Override
    public List<JobApplicationResponseDto> getapplyJob(String uIdStr) {
        Long userID=Long.parseLong(uIdStr);
        List<JobApplication> responseDtos=jobApplicationRepository.findByCandidate_uId(userID);
return responseDtos.stream()
        .map( job->{
            JobApplicationResponseDto jobApplicationResponseDto=new JobApplicationResponseDto();
            jobApplicationResponseDto.setStatus(job.getStatus().name());
            jobApplicationResponseDto.setJobName(job.getJob().getJobTitle());
            jobApplicationResponseDto.setApplyDate(job.getApplyDate());
            return jobApplicationResponseDto;
        }).toList();


    }

    @Override
    public List<AdminApplicationDto> getapplyUsers(String jobIdStr) {
        Long jobId=Long.parseLong(jobIdStr);
        List<JobApplication> extisuser=jobApplicationRepository.findByJob_JobId(jobId);
        return extisuser.stream()
                .map(user->{
                    AdminApplicationDto dto=new AdminApplicationDto();
                    dto.setStatus(user.getStatus().name());
                    dto.setApplyDate(user.getApplyDate());
                    dto.setUserName(user.getCandidate().getFullName());
                    dto.setEmail(user.getCandidate().getEmail());
                    dto.setAId(user.getAId());
                    dto.setUId(user.getCandidate().getUId());
                    dto.setResumeFileName(user.getFileName());
                    return dto;
                }).toList();
    }

    @Override
    public JobApplicationResponseDto rejectLeave(String aIdstr) {
        if (!Pattern.matches("^\\d+$", aIdstr)) {
            throw new JobApplicationIdNotFoundException(
                    HttpStatus.valueOf(UserConstant.BAD_REQUEST_STATUS),
                    UserConstant.JOB_ID_INVALID
            );
        }
        Long lId=Long.parseLong(aIdstr);
        JobApplication job=jobApplicationRepository.findById(lId).orElseThrow(()-> new JobNotFoundException(HttpStatus.valueOf(UserConstant.BAD_REQUEST_STATUS),UserConstant.JOB_NOT_FOUND));

        if (job.getStatus()!=ApplicationStatus.APPLIED){
            throw new IllegalStateException("Leave already processed");
        }

        job.setStatus(ApplicationStatus.REJECTED);
        jobApplicationRepository.save(job);
        return mapper.mapEntitytoDto(job);
    }

    @Override
    public JobApplicationResponseDto acceptLeave(String aIdstr) {
        if (!Pattern.matches("^\\d+$", aIdstr)) {
            throw new JobApplicationIdNotFoundException(
                    HttpStatus.valueOf(UserConstant.BAD_REQUEST_STATUS),
                    UserConstant.JOB_ID_INVALID
            );
        }
        Long lId=Long.parseLong(aIdstr);
        JobApplication job=jobApplicationRepository.findById(lId).orElseThrow(()-> new JobNotFoundException(HttpStatus.valueOf(UserConstant.BAD_REQUEST_STATUS),UserConstant.JOB_NOT_FOUND));

        if (job.getStatus()!=ApplicationStatus.APPLIED){
            throw new IllegalStateException("Leave already processed");
        }

        job.setStatus(ApplicationStatus.SHORTLISTED);
        jobApplicationRepository.save(job);
        return mapper.mapEntitytoDto(job);    }

    @Override
    public Resource viewuserFile(String aIdStr) throws IOException{
        if (!Pattern.matches("^\\d+$", aIdStr)) {
            throw new JobApplicationIdNotFoundException(
                    HttpStatus.valueOf(UserConstant.BAD_REQUEST_STATUS),
                    UserConstant.USER_INVALID_USERID
            );
        }
        Long lId=Long.parseLong(aIdStr);
        JobApplication jobApplication=jobApplicationRepository.findById(lId).orElseThrow(()-> new JobNotFoundException(HttpStatus.valueOf(UserConstant.BAD_REQUEST_STATUS),UserConstant.USER_NOT_FOUND));
        Path path= Paths.get(uploadDirectory,jobApplication.getFileName());
        Resource resource=new UrlResource(path.toUri());
        if (!resource.exists()){
            ResponseEntity.notFound().build();
        }
        return resource;
    }
}
