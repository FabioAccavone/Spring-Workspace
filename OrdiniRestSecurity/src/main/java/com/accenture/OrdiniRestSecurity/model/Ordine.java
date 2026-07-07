package com.accenture.OrdiniRestSecurity.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "ordini")
public class Ordine {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "nome_cliente")
    private String nomeCliente;

    @Column(name = "data_ordine")
    private LocalDate dataOrdine;

    private int quantita;

    @ManyToOne
    @JoinColumn(name = "prodotto_id")
    private Prodotto prodotto;
}
