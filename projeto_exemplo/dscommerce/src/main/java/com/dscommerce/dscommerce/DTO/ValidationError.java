package com.dscommerce.dscommerce.DTO;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class ValidationError extends CustomError{
    private List<FieldMessage> error = new ArrayList<>();



    public ValidationError(Instant timestamp, String status, String error, String path) {
        super(timestamp, status, error, path);
    }
    public List<FieldMessage> getError() {
        return error;
    }
    public void addError(String fieldName, String message){
        error.add(new FieldMessage(fieldName,message));
    }
}
