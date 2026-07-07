package com.accenture.Pizzeria.beans;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "righe_ordine")
@Data
public class RigaOrdine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int quantita;

    @ManyToOne
    @JoinColumn(name = "ordine_id")
    private Ordine ordine;

    @ManyToOne
    @JoinColumn(name = "prodotto_id")
    private Prodotto prodotto;

    public double getSubtotale() {
        return prodotto.getPrezzo() * quantita;
    }

    @Override
    public String toString() {
        return prodotto.getNome() + " x" + quantita + " = " + getSubtotale();
    }
}

