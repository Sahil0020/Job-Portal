package com.sprk.job_portal.exception;

import org.springframework.http.HttpStatus;

public class InvalidInputException extends UserException{

    public InvalidInputException(HttpStatus status, String message){

        super(status,message);
    }
}
