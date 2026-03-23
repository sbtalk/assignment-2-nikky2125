package com.demo.spring.exception;

public class ProductResourceException extends RuntimeException {
    public ProductResourceException(String message) {
        super(message);
    }
}