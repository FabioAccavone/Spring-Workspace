package com.accenture.TestWebApi.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;

@Data
@AllArgsConstructor
@Getter
public class Libro {
    
    private long id;
    private String titolo;
    private String autore;
    private int annoPubblicazione;
    private boolean disponibile;


}
