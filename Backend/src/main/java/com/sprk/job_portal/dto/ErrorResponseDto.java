package com.sprk.job_portal.dto;

import lombok.Data;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

@Data
public class ErrorResponseDto<E> {
    private HttpStatus status;
    private E errorMessage;
    private String apiPath;
    private LocalDateTime timestamp;
}
