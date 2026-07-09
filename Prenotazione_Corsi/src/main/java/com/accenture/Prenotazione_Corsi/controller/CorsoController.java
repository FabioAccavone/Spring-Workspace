package com.accenture.Prenotazione_Corsi.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.accenture.Prenotazione_Corsi.dto.CorsoDTO;
import com.accenture.Prenotazione_Corsi.model.Corso;
import com.accenture.Prenotazione_Corsi.service.CorsoService;

@RestController
public class CorsoController {
    
    private CorsoService corsoService;

    public CorsoController(CorsoService corsoService) {
        this.corsoService = corsoService;
    }

    @GetMapping("/api/corsi/{id}")
    public Corso getById(@PathVariable Long id){
        return corsoService.getById(id);
    }

    @GetMapping("/api/corsi")
    public List<Corso> getAll(){
        return corsoService.getAll();
    }

    @PostMapping("/api/corsi")
    public Corso save(@RequestBody CorsoDTO corsoDTO){
        return corsoService.save(corsoDTO);
    }

    @PutMapping("/api/corsi/{id}")
    public Corso update(@PathVariable Long id, @RequestBody CorsoDTO corsoDTO){
        return corsoService.update(id, corsoDTO);
    }

    @DeleteMapping("/api/corsi/{id}")
    public void delete(@PathVariable Long id){
        corsoService.delete(id);
    }
}
