package com.accenture.GestioneCinema.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.accenture.GestioneCinema.entity.Regista;
import java.util.List;


public interface RegistaRepository extends JpaRepository<Regista, Long>{
    
    List<Regista> findByNazionalita(String nazionalita);

    List<Regista> findByCognomeStartingWith(String cognome);

}
