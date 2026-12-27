package com.dscommerce.dscommerce.Controllers.Handlers;

import com.dscommerce.dscommerce.DTO.CustomError;
import com.dscommerce.dscommerce.DTO.FieldMessage;
import com.dscommerce.dscommerce.DTO.ValidationError;
import com.dscommerce.dscommerce.Services.Exceptions.DatabaseException;
import com.dscommerce.dscommerce.Services.Exceptions.NotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.Instant;

@ControllerAdvice
public class ControllerException {

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<CustomError> custom (NotFoundException e, HttpServletRequest request){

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
