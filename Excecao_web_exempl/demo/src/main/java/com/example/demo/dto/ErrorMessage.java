package com.example.demo.dto;

import java.time.Instant;

public class ErrorMessage  {
    private String field;
    private String msg;

    public ErrorMessage(String field, String msg) {
        this.field = field;
        this.msg = msg;
    }

    public String getField() {
        return field;
    }

    public void setField(String field) {
        this.field = field;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }
}
