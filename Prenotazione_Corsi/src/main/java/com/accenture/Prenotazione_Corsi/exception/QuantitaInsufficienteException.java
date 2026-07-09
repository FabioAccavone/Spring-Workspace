package com.accenture.Prenotazione_Corsi.exception;

public class QuantitaInsufficienteException extends RuntimeException{
    
    public QuantitaInsufficienteException(String message){
        super(message);
    }
}
