package com.demo.spring.exception;

public class ProductFoundException extends RuntimeException {
    public ProductFoundException(String message) {
        super(message);
    }
}