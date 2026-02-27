package com.sprk.job_portal.controller.advice;

import com.sprk.job_portal.dto.ErrorResponseDto;
import com.sprk.job_portal.dto.ResponseDto;
import com.sprk.job_portal.exception.UserException;
import org.jspecify.annotations.Nullable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.View;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestControllerAdvice
public class ExceptioAdvice extends ResponseEntityExceptionHandler {
private final View error;
   public ExceptioAdvice(View error){
    this.error=error;
}

    @Override
    protected @Nullable ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        Map<String,String> validerrors=new HashMap<>();
        BindingResult result=ex.getBindingResult();
        List<ObjectError>allerrors=result.getAllErrors();

        for(ObjectError objectError:allerrors){
            FieldError fieldError= (FieldError) objectError;
            String fieldname= fieldError.getObjectName();
            String msg=fieldError.getDefaultMessage();
            validerrors.put(fieldname,msg);
        }
        ResponseDto<ErrorResponseDto<Map<String,String>>>responseDto=new ResponseDto<>();
        ErrorResponseDto<Map<String,String>>errorResponseDto=new ErrorResponseDto<>();
        errorResponseDto.setErrorMessage(validerrors);
        errorResponseDto.setStatus(HttpStatus.valueOf(status.value()));
        errorResponseDto.setTimestamp(LocalDateTime.now());
        errorResponseDto.setApiPath(request.getDescription(true));
        responseDto.setResponse(errorResponseDto);
        return ResponseEntity.status(status).body(responseDto);
    }

    @ExceptionHandler(UserException.class)
    public ResponseEntity<ResponseDto<ErrorResponseDto<String>>> userException(UserException ex,WebRequest request){
       ResponseDto<ErrorResponseDto<String>>responseDto=new ResponseDto<>();
       ErrorResponseDto<String>errorResponseDto=new ErrorResponseDto<>();
       errorResponseDto.setApiPath(request.getDescription(true));
       errorResponseDto.setErrorMessage(ex.getMessage());
       errorResponseDto.setStatus(ex.getStatus());
       errorResponseDto.setTimestamp(LocalDateTime.now());
       responseDto.setResponse(errorResponseDto);
       return  ResponseEntity.status(ex.getStatus()).body(responseDto);
    }
}
