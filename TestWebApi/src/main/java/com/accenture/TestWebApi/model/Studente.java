package com.accenture.TestWebApi.model;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Studente {

    private int matricola;
    private String nome;
    private String cognome;
    private String citta;
    private LocalDate dataNascita;
}
