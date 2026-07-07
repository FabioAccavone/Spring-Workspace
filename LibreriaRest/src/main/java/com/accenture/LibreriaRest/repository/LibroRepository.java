package com.accenture.LibreriaRest.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.accenture.LibreriaRest.model.Libro;

public interface LibroRepository extends JpaRepository<Libro,Long>{
 
    public List<Libro> findByTitolo(String titolo);
}
