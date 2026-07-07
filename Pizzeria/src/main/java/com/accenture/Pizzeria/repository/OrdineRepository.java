package com.accenture.Pizzeria.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.accenture.Pizzeria.beans.Ordine;

public interface OrdineRepository extends JpaRepository<Ordine, Integer>{
    
}
