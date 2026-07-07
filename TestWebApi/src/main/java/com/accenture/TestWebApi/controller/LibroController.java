package com.accenture.TestWebApi.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.RestController;

import com.accenture.TestWebApi.model.Libro;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
public class LibroController {
    
    private List<Libro> libri = new ArrayList<>(
        List.of(new Libro(1, "Clean Code", "Robert Martin", 2010, true),
            new Libro(2, "Effective Java", "Joshua Bloch", 2022, false),
            new Libro(3, "Spring in Action", "Craig Walls", 2000, true),
            new Libro(4, "Design Patterns",  "Gang of Four", 2004, true),
            new Libro(5, "Java Concurrency", "Brian Goetz", 2020, false)
        )
    );

    @GetMapping("/libri")
    public List<Libro> getAll() {
        return libri;
    }

    @GetMapping("/libri/{id}")
    public Libro get(@PathVariable long id){
        return libri.stream()
                    .filter(l -> l.getId() == id)
                    .findFirst()
                    .get();
    }

    @PostMapping("/libri")
    public Libro save(@RequestBody Libro libro){
        libri.add(libro);
        return libro;
    }

    @PutMapping("/libri/{id}")
    public Libro update(@PathVariable long id, @RequestBody Libro libro){
        Libro lib = libri.stream()
                    .filter(l -> l.getId() == id)
                    .findFirst()
                    .get();
        lib.setTitolo(libro.getTitolo());
        lib.setAutore(libro.getAutore());
        lib.setAnnoPubblicazione(libro.getAnnoPubblicazione());
        lib.setDisponibile(libro.isDisponibile());

        return lib;
    }

    @DeleteMapping("/libri/{id}")
    public void delete(@PathVariable long id){
        Libro lib = libri.stream()
                    .filter(l -> l.getId() == id)
                    .findFirst()
                    .get();
        libri.remove(lib);
    }

    @GetMapping("/libri/autore/{autore}")
    public List<Libro> getByAutore(@PathVariable String autore){
        return libri.stream()
                    .filter(l -> l.getAutore().equals(autore))
                    .toList();
    }

    @GetMapping("/libri/disponibili")
    public List<Libro> getDisponibili(){
        return libri.stream()
                    .filter(l -> l.isDisponibile())
                    .toList();
    }

    @GetMapping("/libri/count")
    public int count(){
        return libri.size();
    }
}
