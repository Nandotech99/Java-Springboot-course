package com.example.demo.controller.handler;

import com.example.demo.dto.*;
import com.example.demo.service.exception.DataIntegrity;
import com.example.demo.service.exception.NotFound;
import jakarta.servlet.http.HttpServletRequest;
import org.hibernate.validator.internal.properties.Field;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.validation.FieldError;


import java.time.Instant;

@ControllerAdvice
public class ControllerException {
    @ExceptionHandler(NotFound.class)
    // METODO PARA EXCEÇÃO DE NÃO ACHAR O RECURSO
    public ResponseEntity<CustomError> notFound (NotFound e, HttpServletRequest request) {
        HttpStatus status = HttpStatus.NOT_FOUND;
        CustomError err = new CustomError(Instant.now(),status.value(),e.getMessage(),request.getRequestURI());
        return ResponseEntity.status(status).body(err);
    }

    // METODO PARA DELETAR O RECURSO SEM AFETAR A INTEGRIDADE REFERENCIAL
    @ExceptionHandler(DataIntegrity.class)
    public ResponseEntity<CustomError> dataintegrity (DataIntegrity e, HttpServletRequest request) {
        HttpStatus status = HttpStatus.BAD_REQUEST;
        CustomError err = new CustomError(Instant.now(),status.value(),e.getMessage(),request.getRequestURI());
        return ResponseEntity.status(status).body(err);
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<CustomError> validarCampos (MethodArgumentNotValidException e, HttpServletRequest request) {
        HttpStatus status = HttpStatus.UNPROCESSABLE_ENTITY;
        ValidationFields err = new ValidationFields(Instant.now(),status.value(),"Dados invalidos",request.getRequestURI());

        for (FieldError f:e.getBindingResult().getFieldErrors()){
            err.addErro(f.getField(),f.getDefaultMessage());
        }
        return ResponseEntity.status(status).body(err);
    }
}
