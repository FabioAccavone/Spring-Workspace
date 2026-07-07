package com.accenture.OrdiniRestSecurity.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.accenture.OrdiniRestSecurity.model.Ordine;

public interface OrdineRepository extends JpaRepository<Ordine, Long>{
    
}
