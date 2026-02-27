package com.sprk.job_portal.controller;

import com.sprk.job_portal.constant.UserConstant;
import com.sprk.job_portal.dto.JobDto;
import com.sprk.job_portal.dto.ResponseDto;
import com.sprk.job_portal.dto.SuccessResponseDto;
import com.sprk.job_portal.service.JobService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
@CrossOrigin(origins = "http://localhost:5173")
@AllArgsConstructor
public class JobController {
    private final JobService jobService;

    @PreAuthorize("hasRole('RECRUITER')")
    @PostMapping("/job")
    public ResponseEntity<ResponseDto<SuccessResponseDto<JobDto>>> addJob(@RequestBody JobDto jobDto){
        JobDto savedjobDto=jobService.addJob(jobDto);
        ResponseDto<SuccessResponseDto<JobDto>>responseDto=new ResponseDto<>();
        SuccessResponseDto<JobDto>successResponseDto=new SuccessResponseDto<>();
        successResponseDto.setMessage(UserConstant.JOB_CRATED_SUCCESSFULLY);
        successResponseDto.setStatus(UserConstant.INSERT_STATUS);
        successResponseDto.setData(savedjobDto);
        responseDto.setResponse(successResponseDto);
        return ResponseEntity.status(UserConstant.INSERT_STATUS).body(responseDto);
    }

    @PreAuthorize("hasAnyRole('RECRUITER','SEEKER')")
    @GetMapping("/job")
    public ResponseEntity<ResponseDto<SuccessResponseDto<List<JobDto>>>> getallJob(){
        List<JobDto> allJob=jobService.getallJob();
        ResponseDto<SuccessResponseDto<List<JobDto>>>responseDto=new ResponseDto<>();
        SuccessResponseDto<List<JobDto>>successResponseDto=new SuccessResponseDto<>();
        successResponseDto.setMessage(UserConstant.JOB_FETCHED_SUCCESSFULLY);
        successResponseDto.setStatus(UserConstant.SUCCESS_STATUS);
        successResponseDto.setData(allJob);
        responseDto.setResponse(successResponseDto);
        return ResponseEntity.status(UserConstant.SUCCESS_STATUS).body(responseDto);
    }

    @PreAuthorize("hasRole('RECRUITER')")
    @DeleteMapping("/job/{jobId}")
    public ResponseEntity<ResponseDto<SuccessResponseDto<JobDto>>> deleteJob(@PathVariable("jobId") String jobStr){
        JobDto savedjobDto=jobService.deleteJob(jobStr);
        ResponseDto<SuccessResponseDto<JobDto>>responseDto=new ResponseDto<>();
        SuccessResponseDto<JobDto>successResponseDto=new SuccessResponseDto<>();
        successResponseDto.setMessage(UserConstant.JOB_DELETED_SUCCESSFULLY);
        successResponseDto.setStatus(UserConstant.SUCCESS_STATUS);
        successResponseDto.setData(savedjobDto);
        responseDto.setResponse(successResponseDto);
        return ResponseEntity.status(UserConstant.SUCCESS_STATUS).body(responseDto);
    }

}
