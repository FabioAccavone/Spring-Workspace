package com.accenture.Prenotazione_Corsi.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "corsi")
public class Corso {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String titolo;
    private String descrizione;
    private String docente;

    @Column(name = "max_partecipanti")
    private int maxPartecipanti;

    private boolean disponibile;

    @OneToMany(mappedBy = "corso")
    @JsonIgnore
    private List<Prenotazione> prenotazioni;
}
