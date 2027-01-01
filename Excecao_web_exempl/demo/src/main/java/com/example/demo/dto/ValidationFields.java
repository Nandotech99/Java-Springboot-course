package com.example.demo.dto;
import java.time.Instant;
import java.util.*;

public class ValidationFields extends CustomError{
    private List<ErrorMessage> errors=new ArrayList<>();

    public ValidationFields(Instant timestamp, Integer status, String error, String path) {
        super(timestamp, status, error, path);
    }

    public List<ErrorMessage> getErrors() {
        return errors;
    }
    public void addErro(String field, String msg){
        errors.add(new ErrorMessage( field, msg));
    }
}
