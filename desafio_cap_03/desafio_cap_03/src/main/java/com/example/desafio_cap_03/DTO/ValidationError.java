package com.example.desafio_cap_03.DTO;
import org.hibernate.validator.internal.properties.Field;

import java.util.ArrayList;

import java.time.Instant;

public class ValidationError extends CustomError{

    private ArrayList<Field> error=new ArrayList<>();

    public ValidationError(Instant timestamp, String status, String error, String path) {
        super(timestamp, status, error, path);
    }


    public void addError(String field, String defaultMessage) {

    }
}
