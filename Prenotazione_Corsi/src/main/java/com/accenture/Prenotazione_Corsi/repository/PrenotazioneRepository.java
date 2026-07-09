package com.accenture.Prenotazione_Corsi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.accenture.Prenotazione_Corsi.model.Prenotazione;

public interface PrenotazioneRepository extends JpaRepository<Prenotazione, Long>{
    
}
