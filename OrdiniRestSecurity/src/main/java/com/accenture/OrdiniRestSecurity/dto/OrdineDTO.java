package com.accenture.OrdiniRestSecurity.dto;

import java.time.LocalDate;

import com.accenture.OrdiniRestSecurity.model.Prodotto;

import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class OrdineDTO {
    
    @NotBlank(message = "Il nome del cliente non può essere vuoto")
    private String nomeCliente;
    @PastOrPresent(message = "La data dell'ordine non può essere nel futuro")
    private LocalDate dataOrdine;
    @Positive(message = "La quantità non può essere negativa")
    private int quantita;
    @Positive(message = "L'id del prodotto non può essere negativa")
    private long prodottoId;
}
