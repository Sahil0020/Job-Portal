package com.sprk.job_portal.dto;

import lombok.Data;

@Data
public class ResponseDto<E> {
    private E response;
}
