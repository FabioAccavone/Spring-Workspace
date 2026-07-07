package com.accenture.OrdiniRestSecurity.exception;

public class NotFoundExeption extends RuntimeException{
    
    public NotFoundExeption(String message){
        super(message);
    }
}
