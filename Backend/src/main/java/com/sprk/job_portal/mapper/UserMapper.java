package com.sprk.job_portal.mapper;

import com.sprk.job_portal.dto.RegisterDto;
import com.sprk.job_portal.dto.UserDto;
import com.sprk.job_portal.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.web.bind.annotation.ModelAttribute;

@Mapper(componentModel = "spring")
public interface UserMapper {
    @Mapping(source = "fullName", target = "fullName")
    @Mapping(source = "email", target = "email")
    @Mapping(source = "phone", target = "phone")
    @Mapping(source = "role", target = "role")
    UserDto mapEntitytoDto(User user);
//    User mapDtotoEntity(UserDto userDto);
    User mapregisterDtotoEntity(RegisterDto registerDto);
}
