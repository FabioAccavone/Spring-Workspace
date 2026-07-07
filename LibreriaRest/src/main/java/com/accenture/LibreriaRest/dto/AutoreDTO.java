package com.accenture.LibreriaRest.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AutoreDTO {
 
    @NotBlank(message = "Il nome non può essere vuoto")
    private String nome;
    @NotBlank(message = "Il cognome non può essere vuoto")
    private String cognome;
    private Long libroId;
}
