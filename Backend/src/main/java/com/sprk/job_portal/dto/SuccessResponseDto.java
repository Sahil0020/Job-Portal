package com.sprk.job_portal.dto;

import lombok.Data;

@Data
public class SuccessResponseDto<E> {
    private int status;
    private String message;
    private E data;

}
