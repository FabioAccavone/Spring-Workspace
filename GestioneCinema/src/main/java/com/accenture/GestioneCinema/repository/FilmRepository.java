package com.accenture.GestioneCinema.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.accenture.GestioneCinema.entity.Film;
import com.accenture.GestioneCinema.entity.Genere;
import com.accenture.GestioneCinema.entity.Regista;

public interface FilmRepository extends JpaRepository<Film, Long> {

    public List<Film> findByGenere(Genere genere);

    public List<Film> findByAnnoUscitaAfter(int annoUscita);

    public List<Film> findByDurataLessThanEqual(int durata);

    //1. Elencare tutti i film diretti da un determinato regista
    @Query("SELECT f FROM Film f WHERE f.regista = :regista")
    List<Film> findFilmByRegista(Regista regista);
}