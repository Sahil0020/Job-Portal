package com.sprk.job_portal.exception;

import org.springframework.http.HttpStatus;

public class JobApplicationIdNotFoundException extends UserException{

    public JobApplicationIdNotFoundException(HttpStatus status, String message){

        super(status,message);
    }
}
