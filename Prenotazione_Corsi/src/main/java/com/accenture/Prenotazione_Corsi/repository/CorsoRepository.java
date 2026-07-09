package com.accenture.Prenotazione_Corsi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.accenture.Prenotazione_Corsi.model.Corso;

public interface CorsoRepository extends JpaRepository<Corso, Long>{
    
}
