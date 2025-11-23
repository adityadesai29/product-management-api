package com.tka.exceptions;

public class EmptyProductListException extends RuntimeException {
    public EmptyProductListException(String message) {
        super(message);
    }
}