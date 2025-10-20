package com.devsu.hackerearth.backend.client.exception;

public class ClientExistException extends RuntimeException{

    public ClientExistException(String message) {
        super(message);
    }

    public ClientExistException(String message, Throwable cause){
        super(message, cause);
    }
    
}
