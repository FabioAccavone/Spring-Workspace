package com.accenture.Pizzeria.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.accenture.Pizzeria.beans.Menu;

public interface MenuRepository extends JpaRepository<Menu, Long>{
    
    List<Menu> findByPizzeNome(String nome);

    //Menu che hanno delle pizze con una media prezzo maggiore ad determinato prezzo
    @Query("SELECT m FROM Menu m JOIN m.pizze p GROUP BY m HAVING AVG(p.prezzo) > :prezzo")
    List<Menu> findMenuWithPizzaAvgPriceGreaterThan(double prezzo);

    //Menu che hanno delle pizze con calorie maggiori rispetto ad un valore, presenti nel menu
    @Query("SELECT DISTINCT m FROM Menu m JOIN m.pizze p WHERE p.calorie > :calorie")
    List<Menu> findMenuWithPizzaHighCalories(int calorie);
}
