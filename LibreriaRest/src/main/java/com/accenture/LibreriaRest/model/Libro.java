package com.accenture.LibreriaRest.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "libri")
public class Libro {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titolo;

    @Column(name = "anno_pubblicazione")
    private int annoPubblicazione;

    @ManyToOne
    @JoinColumn(name = "autore_id")
    private Autore autore;

    @OneToMany(mappedBy = "libro")
    @JsonIgnore
    private List<Recensione> recensioni;
}
