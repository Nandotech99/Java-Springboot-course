package com.example.demo.service.exception;

public class NotFound extends RuntimeException{

    public NotFound(String msg) {
        super(msg);
    }
}
