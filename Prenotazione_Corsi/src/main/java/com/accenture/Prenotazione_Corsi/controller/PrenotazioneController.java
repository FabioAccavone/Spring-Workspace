package com.accenture.Prenotazione_Corsi.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.accenture.Prenotazione_Corsi.dto.PrenotazioneDTO;
import com.accenture.Prenotazione_Corsi.model.Prenotazione;
import com.accenture.Prenotazione_Corsi.service.PrenotazioneService;

@RestController
public class PrenotazioneController {
    
    private PrenotazioneService prenotazioneService;

    public PrenotazioneController(PrenotazioneService prenotazioneService) {
        this.prenotazioneService = prenotazioneService;
    }

    @GetMapping("/api/prenotazioni/{id}")
    public Prenotazione getById(@PathVariable Long id){
        return prenotazioneService.getById(id);
    }

    @GetMapping("/api/prenotazioni")
    public List<Prenotazione> getAll(){
        return prenotazioneService.getAll();
    }

    @PostMapping("/api/prenotazioni")
    public Prenotazione save(@RequestBody PrenotazioneDTO prenotazioneDTO){
        return prenotazioneService.save(prenotazioneDTO);
    }

    @PutMapping("/api/prenotazioni/{id}")
    public Prenotazione update(@PathVariable Long id, @RequestBody PrenotazioneDTO prenotazioneDTO){
        return prenotazioneService.update(id, prenotazioneDTO);
    }

    @DeleteMapping("/api/prenotazioni/{id}")
    public void delete(@PathVariable Long id){
        prenotazioneService.delete(id);
    }
}
