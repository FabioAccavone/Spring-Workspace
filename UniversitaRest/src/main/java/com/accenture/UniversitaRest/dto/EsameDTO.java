package com.accenture.UniversitaRest.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EsameDTO {
    
    @NotBlank(message = "Il nome non può essere BLANK")
    private String nome;
    @NotBlank(message = "L'aula non può essere BLANK")
    private String aula;
}
