package com.sprk.job_portal.exception;

import org.springframework.http.HttpStatus;

public class JobApplicationNotFoundException extends UserException{

    public JobApplicationNotFoundException(HttpStatus status, String message){

        super(status,message);
    }
}
