package com.sprk.job_portal.mapper;

import com.sprk.job_portal.dto.JobDto;
import com.sprk.job_portal.entity.Job;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface JobMapper {
    @Mapping(source = "postedDate",target = "postedDate")
    JobDto mapEntityToDto(Job job);
    @Mapping(target = "jobId", ignore = true)
    @Mapping(target = "postedDate", ignore = true)
    Job mapDtotoEntity(JobDto jobDto);
}
