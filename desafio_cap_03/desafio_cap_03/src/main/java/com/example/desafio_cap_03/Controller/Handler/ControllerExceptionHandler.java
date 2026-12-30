package com.example.desafio_cap_03.Controller.Handler;

import com.example.desafio_cap_03.DTO.CustomError;
import com.example.desafio_cap_03.DTO.FieldMessage;
import com.example.desafio_cap_03.DTO.ValidationError;
import com.example.desafio_cap_03.Service.Exception.DatabaseException;
import com.example.desafio_cap_03.Service.Exception.NotFound;
import org.springframework.http.*;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.MethodArgumentNotValidException;

import java.time.Instant;

@ControllerAdvice
public class ControllerExceptionHandler {

    @ExceptionHandler(NotFound.class)
    public ResponseEntity<CustomError> custom (NotFound e, HttpServletRequest request){

        HttpStatus status=HttpStatus.NOT_FOUND;

        CustomError error=new CustomError(Instant.now(),status.toString(),e.getMessage(),request.getRequestURI());

        return ResponseEntity.status(status).body(error);
    }
    @ExceptionHandler(DatabaseException.class)
    public ResponseEntity<CustomError> dataBaseException (DatabaseException e, HttpServletRequest request){

        HttpStatus status=HttpStatus.BAD_REQUEST;

        CustomError error=new CustomError(Instant.now(),status.toString(),e.getMessage(),request.getRequestURI());

        return ResponseEntity.status(status).body(error);
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<CustomError> validation (MethodArgumentNotValidException e, HttpServletRequest request){

        HttpStatus status=HttpStatus.UNPROCESSABLE_ENTITY;

        ValidationError validationError=new ValidationError(Instant.now(),status.toString(),"Dados invalidos",request.getRequestURI());
        for (FieldError f:e.getBindingResult().getFieldErrors()){
            validationError.addError(f.getField(),f.getDefaultMessage());
        }
        return ResponseEntity.status(status).body(validationError);
    }
}
