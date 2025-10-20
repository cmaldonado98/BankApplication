package com.devsu.hackerearth.backend.account.exception;

public class AccountExistsException extends RuntimeException{

    public AccountExistsException(String message) {
        super(message);
    }

    public AccountExistsException(String message, Throwable cause){
        super(message, cause);
    }
    
}
