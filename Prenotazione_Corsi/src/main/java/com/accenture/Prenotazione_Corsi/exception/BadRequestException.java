package com.accenture.Prenotazione_Corsi.exception;

public class BadRequestException extends RuntimeException{
    
    public BadRequestException(String message){
        super(message);
    }
}
