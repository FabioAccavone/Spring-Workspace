package com.accenture.Prenotazione_Corsi.exception;

public class UnAuthorizedException extends RuntimeException{
    
    public UnAuthorizedException(String message){
        super(message);
    }
}
