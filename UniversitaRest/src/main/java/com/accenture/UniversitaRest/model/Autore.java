package com.accenture.UniversitaRest.model;

import java.time.LocalDate;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "autori")
public class Autore {

    @Id
    @GeneratedValue
    private Long id;

    private String nome;
    private String cognome;
    private String citta;

    @Column(name = "data_nascita")
    private LocalDate dataNascita;

    @OneToMany(mappedBy = "autore")
    @JsonIgnore
    private List<Blog> blogs;
}
