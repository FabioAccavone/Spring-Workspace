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

import com.accenture.LibreriaRest.dto.AutoreDTO;
import com.accenture.LibreriaRest.model.Autore;
import com.accenture.LibreriaRest.service.AutoreService;

@RestController
public class AutoreController {
    
    private AutoreService autoreService;

    public AutoreController(AutoreService autoreService) {
        this.autoreService = autoreService;
    }

    @GetMapping("/autori")
    public List<Autore> getAll(){
        return autoreService.getAll();
    }

    @GetMapping("/autori/{id}")
    public Autore getById(@PathVariable Long id){
        return autoreService.getById(id);
    }

    @GetMapping("/autori/{nome,cognome}")
    public List<Autore> getByNomeECognome(@PathVariable String nome, @PathVariable String cognome){
        return autoreService.getByNomeECognome(nome, cognome);
    }

    @PostMapping("/autori")
    public Autore save(@RequestBody @Validated AutoreDTO autoreDTO, BindingResult bindingResult) {
        if(bindingResult.hasErrors())
            throw new com.accenture.LibreriaRest.exception.BadRequestException(bindingResult.getAllErrors()
                                                        .stream()
                                                        .map(e -> e.getDefaultMessage())
                                                        .collect(Collectors.joining(", "))
                                        );
        return autoreService.save(autoreDTO);
    }

    @PutMapping("/autori/{id}")
    public Autore update(@PathVariable Long id, @RequestBody @Validated AutoreDTO autoreDTO, BindingResult bindingResult) {
        if(bindingResult.hasErrors())
            throw new com.accenture.LibreriaRest.exception.BadRequestException(bindingResult.getAllErrors()
                                                        .stream()
                                                        .map(e -> e.getDefaultMessage())
                                                        .collect(Collectors.joining(", "))
                                        );
        return autoreService.update(id, autoreDTO);
    }

    @DeleteMapping("/autori/{id}")
    public void delte(@PathVariable Long id){
        autoreService.delete(id);
    }
}
