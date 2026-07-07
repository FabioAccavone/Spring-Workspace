package com.accenture.Pizzeria.beans;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import lombok.Data;

@Entity
@Table(name = "tavoli")
@Data
public class Tavolo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "num_tavolo")
    private int numTavolo;

    @Column(name = "num_coperti_max")
    private int numCopertiMax;

    private boolean occupato = false;

    @Transient
    private double costoCoperto;

    @OneToMany(mappedBy = "tavolo")
    private List<Ordine> ordini;

    public Tavolo(int numCopertiMax){
        this.numCopertiMax = numCopertiMax;
    }


    @Override
    public String toString() {
        return "Tavolo [numTavolo=" + numTavolo + ", numCopertiMax=" + numCopertiMax + ", occupato=" + occupato + "]";
    }

    
}
