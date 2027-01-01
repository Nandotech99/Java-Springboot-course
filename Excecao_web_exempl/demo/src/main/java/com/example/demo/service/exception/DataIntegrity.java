package com.example.demo.service.exception;

public class DataIntegrity extends RuntimeException{
    public DataIntegrity(String msg){
        super(msg);
    }
}
