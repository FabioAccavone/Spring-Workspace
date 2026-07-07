package com.accenture.Pizzeria.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.accenture.Pizzeria.beans.RigaOrdine;

public interface RigaOrdineRepository extends JpaRepository<RigaOrdine, Integer> {
    
}
