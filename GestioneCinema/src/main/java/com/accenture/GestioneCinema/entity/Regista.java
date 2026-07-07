package com.accenture.GestioneCinema.entity;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "registi")
@Data
public class Regista {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    
    private String nome;
    private String cognome;
    private String nazionalita;

    @OneToMany(mappedBy = "regista", fetch = FetchType.LAZY)
    private List<Film> films;

    @Override
    public String toString() {
        return "Regista{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", cognome='" + cognome + '\'' +
                ", nazionalita='" + nazionalita + '\'' +
                '}';
    }
}
