package com.accenture.LibreriaRest.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import lombok.Data;

@Data
public class RecensioneDTO {

    @NotBlank(message = "Il contenuto non può essere vuoto")
    private String contenuto;

    @PastOrPresent(message = "La data della recensione non può essere futura")
    private LocalDate dataRecensione;

    private Long libroId;
}
