package com.sprk.job_portal.service;

import com.sprk.job_portal.dto.LoginDto;
import com.sprk.job_portal.dto.LoginResponseDto;
import com.sprk.job_portal.dto.RegisterDto;
import com.sprk.job_portal.dto.UserDto;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface UserService {
    LoginResponseDto loginUser(LoginDto loginDto);

    UserDto registerUser(RegisterDto registerDto);

    UserDto uploadResume(String uidStr, MultipartFile userFileDto)throws IOException;

    UserDto updateUser(String uidStr, UserDto userDto);

    UserDto getById(String uidStr);
}
