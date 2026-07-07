package com.accenture.OrdiniRestSecurity.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class ProdottoDTO {
    
    @NotBlank(message = "Il nome non può essere vuoto")
    private String nome;
    @NotBlank(message = "La descrizione non può essere vuota")
    private String descrizione;
    @Positive(message = "Il prezzo non può essere negativo")
    private double prezzo;
    @Positive(message = "La quantità disponibile non può essere negativa")
    private int quantitaDisponibile;
}
