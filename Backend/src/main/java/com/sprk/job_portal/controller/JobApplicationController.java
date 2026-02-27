package com.sprk.job_portal.controller;

import com.sprk.job_portal.constant.UserConstant;
import com.sprk.job_portal.dto.*;
import com.sprk.job_portal.service.JobApplicationService;
import lombok.AllArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/v1")
@CrossOrigin(origins = "http://localhost:5173")
@AllArgsConstructor
public class JobApplicationController {
    private final JobApplicationService service;

    @PreAuthorize("hasRole('SEEKER')")
    @PostMapping("/jobs/apply")
    public ResponseEntity<ResponseDto<SuccessResponseDto<JobApplicationResponseDto>>> applyJob(@ModelAttribute JobApplicationRequestDto jobApplicationDto)throws IOException {
       JobApplicationResponseDto dto=service.applyJob(jobApplicationDto.getUId(),jobApplicationDto.getJobId(),jobApplicationDto.getFile());
        ResponseDto<SuccessResponseDto<JobApplicationResponseDto>>responseDto=new ResponseDto<>();
        SuccessResponseDto<JobApplicationResponseDto>successResponseDto=new SuccessResponseDto<>();
        successResponseDto.setMessage(UserConstant.RESUME_UPLOADED_SUCCESSFULLY);
        successResponseDto.setStatus(UserConstant.INSERT_STATUS);
        successResponseDto.setData(dto);
        responseDto.setResponse(successResponseDto);
        return ResponseEntity.status(UserConstant.INSERT_STATUS).body(responseDto);
    }

    //user
    @PreAuthorize("hasRole('SEEKER')")
    @GetMapping("/user/application/{uId}")
    public ResponseEntity<ResponseDto<SuccessResponseDto<List<JobApplicationResponseDto>>>> getapplyJob(@PathVariable("uId") String uIdStr) {
        List<JobApplicationResponseDto> dto=service.getapplyJob(uIdStr);
        ResponseDto<SuccessResponseDto<List<JobApplicationResponseDto>>>responseDto=new ResponseDto<>();
        SuccessResponseDto<List<JobApplicationResponseDto>>successResponseDto=new SuccessResponseDto<>();
        successResponseDto.setMessage(UserConstant.ALL_JOB_FETCHED_SUCCESSFULLY);
        successResponseDto.setStatus(UserConstant.SUCCESS_STATUS);
        successResponseDto.setData(dto);
        responseDto.setResponse(successResponseDto);
        return ResponseEntity.status(UserConstant.SUCCESS_STATUS).body(responseDto);
    }

    //admin
    @PreAuthorize("hasRole('RECRUITER')")
    @GetMapping("/jobs/application/{jobId}")
    public ResponseEntity<ResponseDto<SuccessResponseDto<List<AdminApplicationDto>>>> getapplyUsers(@PathVariable("jobId") String jobIdStr) {
        List<AdminApplicationDto> dto=service.getapplyUsers(jobIdStr);
        ResponseDto<SuccessResponseDto<List<AdminApplicationDto>>>responseDto=new ResponseDto<>();
        SuccessResponseDto<List<AdminApplicationDto>>successResponseDto=new SuccessResponseDto<>();
        successResponseDto.setMessage(UserConstant.ALL_USERS_FETCHED_SUCCESSFULLY);
        successResponseDto.setStatus(UserConstant.SUCCESS_STATUS);
        successResponseDto.setData(dto);
        responseDto.setResponse(successResponseDto);
        return ResponseEntity.status(UserConstant.SUCCESS_STATUS).body(responseDto);
    }

    @PreAuthorize("hasRole('RECRUITER')")
    @PutMapping("/accept/{aId}")
    public ResponseEntity<ResponseDto<SuccessResponseDto<JobApplicationResponseDto>>> acceptUser(@PathVariable("aId") String aIdstr){
        JobApplicationResponseDto dto=service.acceptLeave(aIdstr);
        ResponseDto<SuccessResponseDto<JobApplicationResponseDto>> responseDto=new ResponseDto<>();
        SuccessResponseDto<JobApplicationResponseDto>successResponseDto=new SuccessResponseDto<>();
        successResponseDto.setData(dto);
        successResponseDto.setStatus(UserConstant.SUCCESS_STATUS);
        successResponseDto.setMessage(UserConstant.USER_HIRED_SUCCESSFULLY);
        responseDto.setResponse(successResponseDto);
        return ResponseEntity.status(HttpStatus.valueOf(UserConstant.SUCCESS_STATUS)).body(responseDto);
    }

    @PreAuthorize("hasRole('RECRUITER')")
    @PutMapping("/reject/{aId}")
    public ResponseEntity<ResponseDto<SuccessResponseDto<JobApplicationResponseDto>>> rejectUser(@PathVariable("aId") String aIdstr){
        JobApplicationResponseDto dto=service.rejectLeave(aIdstr);
        ResponseDto<SuccessResponseDto<JobApplicationResponseDto>> responseDto=new ResponseDto<>();
        SuccessResponseDto<JobApplicationResponseDto>successResponseDto=new SuccessResponseDto<>();
        successResponseDto.setData(dto);
        successResponseDto.setStatus(UserConstant.SUCCESS_STATUS);
        successResponseDto.setMessage(UserConstant.USER_REJECTED_SUCCESSFULLY);
        responseDto.setResponse(successResponseDto);
        return ResponseEntity.status(HttpStatus.valueOf(UserConstant.SUCCESS_STATUS)).body(responseDto);
    }

//    @PreAuthorize("hasRole('RECRUITER')")
    @GetMapping("/user/view/{aId}")
    public ResponseEntity<Resource> viewUserresume(@PathVariable("aId") String aIdStr) throws IOException {
        Resource dto=service.viewuserFile(aIdStr);
        return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION,"inline; filename=\""+dto.getFilename()+"\"") .contentType(MediaType.APPLICATION_PDF).body( dto);

    }
//    @PreAuthorize("hasRole('RECRUITER')")
    @GetMapping("/user/download/{aId}")
    public ResponseEntity<Resource> downloadUserresume(@PathVariable("aId") String aIdStr) throws IOException {
        Resource dto=service.viewuserFile(aIdStr);
        return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION,"attachment; filename=\""+dto.getFilename()+"\"").body( dto);

    }



}
