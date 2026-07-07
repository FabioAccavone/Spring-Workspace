package com.accenture.UniversitaRest.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class AutoreDTO {
    
    @NotBlank(message = "Il nome non può essere vuoto")
    private String nome;
    @NotBlank(message = "Il cognome non può essere vuoto")
    private String cognome;
    @NotBlank(message = "La città non può essere vuoto")
    private String citta;
    @NotNull(message = "La data di nascita non può essere nulla")
    @PastOrPresent(message = "La data non può essere nel presente o nel futuro")
    private LocalDate dataNascita;
    @Positive(message = "L'id del blog non può essere negativo")
    private Long blogId;
}
