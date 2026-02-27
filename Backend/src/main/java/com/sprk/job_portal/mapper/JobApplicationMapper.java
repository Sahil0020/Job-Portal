package com.sprk.job_portal.mapper;

import com.sprk.job_portal.dto.JobApplicationRequestDto;
import com.sprk.job_portal.dto.JobApplicationResponseDto;
import com.sprk.job_portal.dto.JobDto;
import com.sprk.job_portal.entity.Job;
import com.sprk.job_portal.entity.JobApplication;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface JobApplicationMapper {
    JobApplicationResponseDto mapEntitytoDto(JobApplication job);
    JobApplication mapDtotoEntity(JobApplicationRequestDto requestDto);
}
