package com.accenture.GestioneCinema.entity;

import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "proiezioni")
@Data
public class Proiezione {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private LocalDate data;
    private LocalTime orario;

    @Column(name = "posti_disponibili")
    private int postiDisponibili;

    @ManyToOne
    @JoinColumn(name = "film_id")
    private Film film;

    @ManyToOne
    @JoinColumn(name = "sala_id")
    private Sala sala;

    @Override
    public String toString() {
        return "Proiezione{" +
                "id=" + id +
                ", data=" + data +
                ", orario=" + orario +
                ", postiDisponibili=" + postiDisponibili +
                ", film=" + (film != null
                    ? "Film{id=" + film.getId() + ", titolo='" + film.getTitolo() + "'}"
                    : null) +
                ", sala=" + (sala != null
                    ? "Sala{id=" + sala.getId() + ", nomeSala='" + sala.getNomeSala() + "'}"
                    : null) +
                '}';
    }
}
