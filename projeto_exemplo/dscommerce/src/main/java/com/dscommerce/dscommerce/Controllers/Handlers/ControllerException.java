package com.dscommerce.dscommerce.Controllers.Handlers;

import com.dscommerce.dscommerce.Services.Exceptions.DatabaseException;
import com.dscommerce.dscommerce.Services.Exceptions.NotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
}
