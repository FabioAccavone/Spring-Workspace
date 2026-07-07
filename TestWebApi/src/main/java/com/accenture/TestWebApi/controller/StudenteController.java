package com.accenture.TestWebApi.controller;

import org.springframework.web.bind.annotation.RestController;

import com.accenture.TestWebApi.model.Studente;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.PutMapping;




@RestController
public class StudenteController {
    
    private List<Studente> studenti = new ArrayList<>();

    @GetMapping("studenti/{matricola}")
    public Studente getStudente(@PathVariable int matricola) {
        return studenti.stream().filter(s -> s.getMatricola() == matricola).findFirst().get();
    }
    
    @GetMapping("studenti")
    public List<Studente> getStudenti(){
        return studenti;
    }

    @PostMapping("studenti")
    @ResponseStatus(HttpStatus.CREATED)
    public Studente save(@RequestBody Studente studente) {
        studenti.add(studente);
        return studente;
    }

    @PutMapping("studenti/{id}")
    public ResponseEntity<Studente> update(@PathVariable int id, @RequestBody Studente studente) {
    
        Studente sMod = studenti.stream().filter(s -> s.getMatricola() == id).findFirst().get();

        sMod.setNome(studente.getNome());
        sMod.setCognome(studente.getCognome());
        sMod.setCitta(studente.getCitta());            sMod.setDataNascita(studente.getDataNascita());
        
        return new ResponseEntity<>(sMod, HttpStatus.ACCEPTED);
    }

    @GetMapping("studenti/nome_cognome")
    public List<Studente> getByNomeCognome(@RequestParam String nome, String cognome){

        return studenti.stream()
                        .filter(s -> s.getNome().equalsIgnoreCase(nome) && s.getCognome().equalsIgnoreCase(cognome))
                        .toList();
    }
    
}
