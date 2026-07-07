package com.accenture.PrimoProgettoSpring.beans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Data
@Component
@Entity
public class Computer {
    
    @Id
    @GeneratedValue
    private long id;

    @Value("${computer.nome}")
    private String nome;
    @Value("${computer.marca}")
    private String marca;
    @Value("${computer.costo}")
    private String costo;

    @ManyToOne
    @JoinColumn(name = "persona_id")
    private Persona persona;
}
