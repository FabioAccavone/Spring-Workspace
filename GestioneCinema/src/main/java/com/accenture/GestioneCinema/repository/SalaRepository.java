package com.accenture.GestioneCinema.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.accenture.GestioneCinema.entity.Film;
import com.accenture.GestioneCinema.entity.Sala;

public interface SalaRepository extends JpaRepository<Sala, Long>{
    
    //2. Elencare tutte le sale che proiettano un determinato film
    @Query("SELECT DISTINCT s FROM Sala s JOIN s.proiezioni p WHERE p.film = :film")
    List<Sala> findByFilm(Film film);
}
