package com.sprk.job_portal.controller;

import com.sprk.job_portal.constant.UserConstant;
import com.sprk.job_portal.dto.*;
import com.sprk.job_portal.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api/v1")
@CrossOrigin(origins = "http://localhost:5173")
@AllArgsConstructor
public class UserController {
    private final UserService service;
    @PreAuthorize("hasRole('SEEKER')")
    @PutMapping("/user/resume/{uId}")
    public ResponseEntity<ResponseDto<SuccessResponseDto<UserDto>>> uploadResume(@PathVariable("uId") String uidStr,@RequestParam MultipartFile userFileDto)throws IOException {
        UserDto fileDto=service.uploadResume(uidStr, userFileDto);
        ResponseDto<SuccessResponseDto<UserDto>>responseDto=new ResponseDto<>();
        SuccessResponseDto<UserDto>successResponseDto=new SuccessResponseDto<>();
        successResponseDto.setMessage(UserConstant.RESUME_UPLOADED_SUCCESSFULLY);
        successResponseDto.setStatus(UserConstant.INSERT_STATUS);
        successResponseDto.setData(fileDto);
        responseDto.setResponse(successResponseDto);
        return ResponseEntity.status(UserConstant.INSERT_STATUS).body(responseDto);

    }
    @PreAuthorize("hasAnyRole('SEEKER','RECRUITER')")
    @PutMapping("/user/{uId}")
    public ResponseEntity<ResponseDto<SuccessResponseDto<UserDto>>> updateUser(@PathVariable("uId") String uidStr,@RequestBody UserDto userDto){
        UserDto user=service.updateUser(uidStr,userDto );
        ResponseDto<SuccessResponseDto<UserDto>>responseDto=new ResponseDto<>();
        SuccessResponseDto<UserDto>successResponseDto=new SuccessResponseDto<>();
        successResponseDto.setMessage(UserConstant.USER_UPDATED_SUCCESSFULLY);
        successResponseDto.setStatus(UserConstant.INSERT_STATUS);
        successResponseDto.setData(user);
        responseDto.setResponse(successResponseDto);
        return ResponseEntity.status(UserConstant.INSERT_STATUS).body(responseDto);

    }
    @PreAuthorize("hasAnyRole('SEEKER','RECRUITER')")
    @GetMapping("/user/{uId}")
    public ResponseEntity<ResponseDto<SuccessResponseDto<UserDto>>> getById(@PathVariable("uId") String uidStr){
        UserDto BYId=service.getById(uidStr);
        ResponseDto<SuccessResponseDto<UserDto>>responseDto=new ResponseDto<>();
        SuccessResponseDto<UserDto>successResponseDto=new SuccessResponseDto<>();
        successResponseDto.setMessage(UserConstant.USERS_FETCHED_SUCCESSFULLY);
        successResponseDto.setStatus(UserConstant.SUCCESS_STATUS);
        successResponseDto.setData(BYId);
        responseDto.setResponse(successResponseDto);
        return ResponseEntity.status(UserConstant.SUCCESS_STATUS).body(responseDto);
    }

}
