package com.sprk.job_portal.exception;

import org.springframework.http.HttpStatus;

public class EmailAlreadyExistsException extends UserException{

    public EmailAlreadyExistsException(HttpStatus status, String message){
super(status,message);
    }
}
