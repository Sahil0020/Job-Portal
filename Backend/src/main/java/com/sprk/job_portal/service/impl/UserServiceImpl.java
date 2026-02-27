package com.sprk.job_portal.service.impl;

import com.sprk.job_portal.constant.UserConstant;
import com.sprk.job_portal.dto.LoginDto;
import com.sprk.job_portal.dto.LoginResponseDto;
import com.sprk.job_portal.dto.RegisterDto;
import com.sprk.job_portal.dto.UserDto;
import com.sprk.job_portal.entity.User;
import com.sprk.job_portal.exception.EmailNotFoundException;
import com.sprk.job_portal.exception.IncorrectPasswordException;
import com.sprk.job_portal.exception.UserNotFoundException;
import com.sprk.job_portal.mapper.UserMapper;
import com.sprk.job_portal.repository.UserRepository;
import com.sprk.job_portal.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.regex.Pattern;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserMapper userMapper;

    private final UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private JwtService jwtService;
    @Value("${file.upload-dir}")
    private String uploadDirectory;
    @Override
    public LoginResponseDto loginUser(LoginDto loginDto) {
        User user=userRepository.findByEmail(loginDto.getEmail()).orElseThrow(()->new EmailNotFoundException(HttpStatus.valueOf(UserConstant.BAD_REQUEST_STATUS),UserConstant.EMAIL_INVALID));
        if (!passwordEncoder.matches(loginDto.getPassword(),user.getPassword())){
            throw new IncorrectPasswordException(HttpStatus.valueOf(UserConstant.BAD_REQUEST_STATUS),UserConstant.PASSWORD_INVALID);
        }
        String token=jwtService.generateToken(loginDto, user.getRole().name());

        UserDto userDto=userMapper.mapEntitytoDto(user);
        return new LoginResponseDto(token,userDto);
    }

    @Override
    public UserDto registerUser(RegisterDto registerDto) {
       User user=new User();
       user.setRole(registerDto.getRole());
       user.setEmail(registerDto.getEmail());
       user.setPassword(passwordEncoder.encode(registerDto.getPassword()));
       user.setFullName(registerDto.getFullName());

       User save=userRepository.save(user);

       UserDto userDto=new UserDto();
        userDto.setUId(save.getUId());

        userDto.setEmail(save.getEmail());
       userDto.setRole(save.getRole());
       userDto.setFullName(save.getFullName());
       return userDto;
    }

    @Override
    public UserDto uploadResume(String uidStr, MultipartFile userFileDto)throws IOException {
        if (!Pattern.matches("^\\d+$",uidStr)){
            throw new UserNotFoundException(HttpStatus.valueOf(UserConstant.BAD_REQUEST_STATUS),UserConstant.USER_INVALID_USERID);
        }
        Long uid=Long.parseLong(uidStr);
        User user=userRepository.findById(uid).orElseThrow(()-> new UserNotFoundException(HttpStatus.valueOf(UserConstant.BAD_REQUEST_STATUS),UserConstant.USER_NOT_FOUND) );
        if (userFileDto.isEmpty()) {
            throw new RuntimeException("Resume file is required");
        }
        user.setFileName(userFileDto.getOriginalFilename());
        user.setFilePath(uploadDirectory+"/"+userFileDto.getOriginalFilename());
        File dir=new File(uploadDirectory);
        File destination=new File(dir,userFileDto.getOriginalFilename());
        userFileDto.transferTo(destination);
        userRepository.save(user);
        return userMapper.mapEntitytoDto(user);

    }

    @Override
    public UserDto updateUser(String uidStr, UserDto userDto) {
        if (!Pattern.matches("^\\d+$",uidStr)){
            throw new UserNotFoundException(HttpStatus.valueOf(UserConstant.BAD_REQUEST_STATUS),UserConstant.USER_INVALID_USERID);
        }
        Long uid=Long.parseLong(uidStr);
        User user=userRepository.findById(uid).orElseThrow(()-> new UserNotFoundException(HttpStatus.valueOf(UserConstant.BAD_REQUEST_STATUS),UserConstant.USER_NOT_FOUND) );
        user.setFullName(userDto.getFullName());
        user.setPhone(userDto.getPhone());
        user.setSkills(userDto.getSkills());
        user.setEmail(userDto.getEmail());
        user.setExperience(userDto.getExperience());
        userRepository.save(user);
        return userMapper.mapEntitytoDto(user);
    }

    @Override
    public UserDto getById(String uidStr) {
        if (!Pattern.matches("^\\d+$",uidStr)){
            throw new UserNotFoundException(HttpStatus.valueOf(UserConstant.BAD_REQUEST_STATUS),UserConstant.USER_INVALID_USERID);
        }
        Long uid=Long.parseLong(uidStr);
        User user=userRepository.findById(uid).orElseThrow(()-> new UserNotFoundException(HttpStatus.valueOf(UserConstant.BAD_REQUEST_STATUS),UserConstant.USER_NOT_FOUND) );
        return userMapper.mapEntitytoDto(user);
    }
}
