package com.accenture.Pizzeria.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.accenture.Pizzeria.beans.Ingrediente;

public interface IngredienteRepository extends JpaRepository<Ingrediente, Long>{
    
    List<Ingrediente> findByPrezzoLessThan(double prezzo);

    List<Ingrediente> findByCalorieGreaterThan(int calorie);

    //Cerca ingredietni che contengono una stringa dentro il nome
    @Query("SELECT i FROM Ingrediente i WHERE i.nome LIKE %:nome%")
    List<Ingrediente> searchByNome(String nome);

    //Pizze ordinate in modo crescente per prezzo 
    @Query("SELECT i FROM Ingrediente i ORDER BY i.prezzo ASC")
    List<Ingrediente> orderByPrezzoAsc();
}
