package com.example.pharmacy.exception;

public class DatabaseOperationException extends RuntimeException {
    public DatabaseOperationException(String message, Exception ex) {
        super(message);
        System.out.print("This is the root error"+ ex);
    }
}