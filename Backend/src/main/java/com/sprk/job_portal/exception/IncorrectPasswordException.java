package com.sprk.job_portal.exception;

import org.springframework.http.HttpStatus;

public class IncorrectPasswordException extends UserException{

    public IncorrectPasswordException(HttpStatus status, String message){
super(status,message);
    }
}
