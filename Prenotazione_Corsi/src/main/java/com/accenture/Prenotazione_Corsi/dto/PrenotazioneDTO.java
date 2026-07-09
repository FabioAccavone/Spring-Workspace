package com.accenture.Prenotazione_Corsi.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class PrenotazioneDTO {
    
    private LocalDate data;
    

    private long userId;

    private long corsoId;
}
