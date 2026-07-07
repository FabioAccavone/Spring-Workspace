package com.accenture.OrdiniRestSecurity.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.accenture.OrdiniRestSecurity.model.Prodotto;

public interface ProdottoRepository extends JpaRepository<Prodotto, Long>{

    
} 