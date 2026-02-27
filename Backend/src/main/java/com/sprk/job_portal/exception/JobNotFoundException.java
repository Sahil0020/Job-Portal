package com.sprk.job_portal.exception;

import org.springframework.http.HttpStatus;

public class JobNotFoundException extends UserException{

    public JobNotFoundException(HttpStatus status, String message){

        super(status,message);
    }
}
