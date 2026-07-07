package com.accenture.Pizzeria.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.accenture.Pizzeria.beans.Bevanda;

public interface BevandaRepository extends JpaRepository<Bevanda, Long> {
    
    List<Bevanda> findByPrezzoLessThan(double prezzo);

    List<Bevanda> findByCalorieLessThan(int calorie);

    //Cerca bevande che contengono una stringa dentro il nome
    @Query("SELECT b FROM Bevanda b WHERE b.nome LIKE %:nome%")
    List<Bevanda> searchByNome(String nome);

    //Bevande ordinate per numero di calorie
    @Query("SELECT b FROM Bevanda b ORDER BY b.calorie DESC")
    List<Bevanda> orderByCalorieDesc();
}
