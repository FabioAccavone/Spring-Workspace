package com.accenture.OrdiniRestSecurity.exception;

public class ProdottoNotFoundException extends RuntimeException{
    
    public ProdottoNotFoundException(String message){
        super(message);
    }
}
