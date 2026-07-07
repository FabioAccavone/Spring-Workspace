package com.accenture.Pizzeria.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.accenture.Pizzeria.beans.Tavolo;

public interface TavoloRepository extends JpaRepository<Tavolo, Integer>{
    
}
