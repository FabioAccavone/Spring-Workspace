package com.accenture.UniversitaRest.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class StudenteEsameDTO {
    
    @PastOrPresent(message = "La data dell'esame non può essere nel futuro")
    private LocalDate dataEsame;
    @Positive(message = "Il voto non può essere negativo")
    private int voto;
    @Positive(message = "L'id dello studente non può essere negativo")
    private Integer studenteId;
    @Positive(message = "L'id dell'esame non può essere negativo")
    private long esameId;
}
