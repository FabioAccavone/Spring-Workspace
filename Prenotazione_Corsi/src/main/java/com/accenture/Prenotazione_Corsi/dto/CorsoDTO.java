package com.accenture.Prenotazione_Corsi.dto;

import lombok.Data;

@Data
public class CorsoDTO {
            
    private String titolo;
    private String descrizione;
    private String docente;

    private int maxPartecipanti;

    private boolean disponibile;

}
