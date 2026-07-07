package com.accenture.Pizzeria.beans;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalTime;
import java.util.List;

@Entity
@Table(name = "ordini")
@Data
public class Ordine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String stato;

    @Column(name = "num_coperti")
    private int numCoperti;

    private LocalTime ora;

    @ManyToOne
    @JoinColumn(name = "tavolo_id")
    private Tavolo tavolo;

    @OneToMany(mappedBy = "ordine", cascade = CascadeType.ALL)
    private List<RigaOrdine> righe;

    public double calcolaTotale() {

        double totaleProdotti = righe.stream()
                .mapToDouble(RigaOrdine::getSubtotale)
                .sum();

        double totaleCoperti = numCoperti * tavolo.getCostoCoperto();

        return totaleProdotti + totaleCoperti;
    }
}
