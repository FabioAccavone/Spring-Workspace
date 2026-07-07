package com.accenture.PrimoProgettoSpring.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.accenture.PrimoProgettoSpring.beans.Persona;

/*
    Il repository è responsabile della connessione al DB
    e dei metodi CRUD della classe DAO e non solo
*/
public interface PersonaRepository extends JpaRepository<Persona, Long>{ 
                                                        //classe da gestire, tipo chiave primaria
    public List<Persona> findByNome(String nome); //derived query, sa già cosa fare

    public List<Persona> findByNomeLike(String nome);
}
