package com.accenture.GestioneCinema.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.accenture.GestioneCinema.entity.Proiezione;
import java.util.List;
import com.accenture.GestioneCinema.entity.Film;
import java.time.LocalDate;



public interface ProiezioneRepository extends JpaRepository<Proiezione, Long>{
    
    List<Proiezione> findByFilm(Film film);

    List<Proiezione> findByData(LocalDate data);

    List<Proiezione> findByPostiDisponibiliGreaterThanEqual(int postiDisponibili);

    //3. Elencare tutte le proiezioni di un film ordinate per data
    @Query("SELECT p FROM Proiezione p WHERE p.film = :film ORDER BY p.data")
    List<Proiezione> findByFilmOrderByData(Film film);
}
