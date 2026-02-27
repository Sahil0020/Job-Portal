package com.sprk.job_portal.exception;

import org.springframework.http.HttpStatus;

public class EmailNotFoundException extends UserException{

    public EmailNotFoundException(HttpStatus status, String message){

        super(status,message);
    }
}
