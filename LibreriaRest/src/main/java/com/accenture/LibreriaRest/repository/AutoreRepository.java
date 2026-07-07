package com.accenture.LibreriaRest.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.accenture.LibreriaRest.model.Autore;

public interface AutoreRepository extends JpaRepository<Autore, Long>{
    
    public List<Autore> getByNomeAndCognome(String nome, String cognome);
}
