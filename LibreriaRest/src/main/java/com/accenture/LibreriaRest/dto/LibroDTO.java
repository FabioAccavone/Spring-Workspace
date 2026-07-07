package com.accenture.LibreriaRest.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class LibroDTO {
    
    @NotBlank(message = "Il titolo non può essere vuoto")
    private String titolo;
    @Positive(message = "L'anno di pubblicazione non può essere negativo")
    private int annoPubblicazione;

    private Long autoreId;
}
