package com.accenture.UniversitaRest.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class BlogDTO {
    
    @NotBlank(message = "La categoria non può essere vuoto")
    private String categoria;
    @NotBlank(message = "Il titolo non può essere vuoto")
    private String titolo;
    @NotBlank(message = "Il contenuto non può essere vuoto")
    private String contenuto;
    @Positive(message =  "Il Tempo di Lettura non può essere negativo")
    private int tempoLettura;
    @Positive(message = "L'id dell'autore non può essere negativo")
    private Long autoreId;
}
