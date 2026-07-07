package com.accenture.LibreriaRest.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.accenture.LibreriaRest.dto.LibroDTO;
import com.accenture.LibreriaRest.model.Libro;
import com.accenture.LibreriaRest.service.LibroService;

@RestController
public class LibroController {
    
    private LibroService libroService;

    public LibroController(LibroService libroService) {
        this.libroService = libroService;
    }

    @GetMapping("/libri")
    public List<Libro> getAll(){
        return libroService.getAll();
    }

    @GetMapping("/libri/{id}")
    public Libro getById(@PathVariable Long id){
        return libroService.getById(id);
    }

    @GetMapping("/libri/{titolo}")
    public List<Libro> getByTitoloo(@PathVariable String titolo){
        return libroService.getByTitolo(titolo);
    }

    @PostMapping("/libri")
    public Libro save(@RequestBody @Validated LibroDTO libroDTO, BindingResult bindingResult){
        if(bindingResult.hasErrors())
            throw new com.accenture.LibreriaRest.exception.BadRequestException(bindingResult.getAllErrors()
                                                        .stream()
                                                        .map(e -> e.getDefaultMessage())
                                                        .collect(Collectors.joining(", "))
                                        );
        return libroService.save(libroDTO);
    }

    @PutMapping("/libri/{id}")
    public Libro update(@PathVariable Long id, @RequestBody @Validated LibroDTO libroDTO, BindingResult bindingResult){
        if(bindingResult.hasErrors())
            throw new com.accenture.LibreriaRest.exception.BadRequestException(bindingResult.getAllErrors()
                                                        .stream()
                                                        .map(e -> e.getDefaultMessage())
                                                        .collect(Collectors.joining(", "))
                                        );
        return libroService.update(id, libroDTO);
    }

    @DeleteMapping("/libri/{id}")
    public void delete(@PathVariable Long id){
        libroService.delete(id);
    }
}
