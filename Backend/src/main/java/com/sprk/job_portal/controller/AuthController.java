package com.sprk.job_portal.controller;

import com.sprk.job_portal.constant.UserConstant;
import com.sprk.job_portal.dto.*;
import com.sprk.job_portal.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
@CrossOrigin(origins = "http://localhost:5173")
@AllArgsConstructor
public class AuthController {
    private final UserService userService;

    @PostMapping("/login")
    public ResponseEntity<ResponseDto<SuccessResponseDto<LoginResponseDto>>> loginUser(@RequestBody LoginDto loginDto){
        LoginResponseDto loginResponseDto=userService.loginUser(loginDto);
        ResponseDto<SuccessResponseDto<LoginResponseDto>>responseDto=new ResponseDto<>();
        SuccessResponseDto<LoginResponseDto>successResponseDto=new SuccessResponseDto<>();
        successResponseDto.setData(loginResponseDto);
        successResponseDto.setStatus(UserConstant.INSERT_STATUS);
        successResponseDto.setMessage(UserConstant.LOGIN_SUCCESSFULLY);
        responseDto.setResponse(successResponseDto);
        return ResponseEntity.status(HttpStatus.valueOf(UserConstant.SUCCESS_STATUS)).body(responseDto);

    }
    @PostMapping("/register")
    public ResponseEntity<ResponseDto<SuccessResponseDto<UserDto>>> registerUser(@RequestBody RegisterDto registerDto){
        UserDto userDto=userService.registerUser(registerDto);
        ResponseDto<SuccessResponseDto<UserDto>>responseDto=new ResponseDto<>();
        SuccessResponseDto<UserDto>successResponseDto=new SuccessResponseDto<>();
        successResponseDto.setData(userDto);
        successResponseDto.setStatus(UserConstant.INSERT_STATUS);
        successResponseDto.setMessage(UserConstant.LOGIN_SUCCESSFULLY);
        responseDto.setResponse(successResponseDto);
        return ResponseEntity.status(HttpStatus.valueOf(UserConstant.SUCCESS_STATUS)).body(responseDto);

    }
}
