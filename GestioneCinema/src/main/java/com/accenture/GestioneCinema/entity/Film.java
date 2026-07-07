package com.accenture.GestioneCinema.entity;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "film")
@Data
public class Film {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titolo;
    
    @Enumerated(EnumType.STRING)
    private Genere genere;

    private int durata;

    @Column(name = "anno_uscita")
    private int annoUscita;

    @ManyToOne
    @JoinColumn(name = "registra_id")
    private Regista regista;

    @OneToMany(mappedBy = "film", fetch = FetchType.LAZY)
    private List<Proiezione> proiezioni;

    @Override
    public String toString() {
        return "Film{" +
                "id=" + id +
                ", titolo='" + titolo + '\'' +
                ", genere=" + genere +
                ", durata=" + durata +
                ", annoUscita=" + annoUscita +
                ", regista=" + (regista != null
                    ? "Regista{id=" + regista.getId() +
                    ", nome='" + regista.getNome() + '\'' +
                    ", cognome='" + regista.getCognome() + '\'' +
                    "}"
                    : null) +
                '}';
    }
}
