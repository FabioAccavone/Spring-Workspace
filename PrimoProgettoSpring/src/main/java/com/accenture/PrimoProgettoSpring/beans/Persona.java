package com.accenture.PrimoProgettoSpring.beans;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.ToString;

@Data

@Entity
@Table(name = "persone")
@ToString(exclude = "computer")
public class Persona {
    
    @Id
    @GeneratedValue
    private long id;

    private String nome;
    private String cognome;
    private String indirizzo;

    @Column(name = "data_nascita")
    private LocalDate dataNascita;
    
    @Autowired
    @OneToMany(mappedBy = "persona")
    private List<Computer> computer;
}
