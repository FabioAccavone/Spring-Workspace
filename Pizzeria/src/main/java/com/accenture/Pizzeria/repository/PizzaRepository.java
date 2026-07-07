package com.accenture.Pizzeria.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.accenture.Pizzeria.beans.Pizza;

public interface PizzaRepository extends JpaRepository<Pizza, Long>{
    
    List<Pizza> findByCalorieGreaterThan(int calorie);

    List<Pizza> findByPrezzoLessThan(double prezzo);

    //Cerca pizze che contengono una stringa nel nome
    @Query("SELECT p FROM Pizza p WHERE p.nome LIKE %:nome%")
    List<Pizza> searchByNome(String nome);

    //Pizze ordinate in modo crescente per prezzo
    @Query("SELECT p FROM Pizza p ORDER BY p.prezzo DESC")
    List<Pizza> findAllOrderByPrezzoDesc();
}
