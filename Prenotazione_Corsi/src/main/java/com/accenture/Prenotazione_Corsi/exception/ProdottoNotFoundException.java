package com.accenture.Prenotazione_Corsi.exception;

public class ProdottoNotFoundException extends RuntimeException{
    
    public ProdottoNotFoundException(String message){
        super(message);
    }
}
