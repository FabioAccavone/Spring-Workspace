package com.accenture.GestioneCinema.entity;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "sale")
@Data
public class Sala {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "nome_sala")
    private String nomeSala;

    private int capienza;

    @OneToMany(mappedBy = "sala", fetch = FetchType.LAZY)
    private List<Proiezione> proiezioni;

    @Override
    public String toString() {
        return "Sala{" +
                "id=" + id +
                ", nomeSala='" + nomeSala + '\'' +
                ", capienza=" + capienza +
                '}';
    }
}
