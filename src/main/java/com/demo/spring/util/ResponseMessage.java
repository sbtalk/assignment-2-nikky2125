package com.demo.spring.util;

public class ResponseMessage {
    private String status;

    public ResponseMessage() {

    }
    public ResponseMessage(String status) {
        this.status = status;
    }

    public String getMessage() {
        return status;
    }
    public void setMessage(String Status) {
        this.status = status;
    }

}
