package com.example.desafio_cap_03.DTO;

import java.util.ArrayList;

import java.time.Instant;

public class ValidationError extends CustomError{

    private ArrayList<FieldMessage> errors=new ArrayList<>();

    public ValidationError(Instant timestamp, int status, String error, String path) {
        super(timestamp, status, error, path);
    }
    public void addError(String field, String defaultMessage) {
    errors.add(new FieldMessage(field,defaultMessage));
    }

    public ArrayList<FieldMessage> getErrors() {
        return errors;
    }
}
