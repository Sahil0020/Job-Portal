package com.sprk.job_portal.exception;

import lombok.Data;
import org.springframework.http.HttpStatus;

@Data
public class UserException extends RuntimeException{
private HttpStatus status;
    public UserException(HttpStatus status, String message){
super(message);
this.status=status;
    }
}
