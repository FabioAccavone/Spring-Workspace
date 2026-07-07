package com.accenture.LibreriaRest.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.accenture.LibreriaRest.dto.RecensioneDTO;
import com.accenture.LibreriaRest.model.Recensione;
import com.accenture.LibreriaRest.service.RecensioneService;

@RestController
public class RecensioneController {
    
    RecensioneService recensioneService;

    public RecensioneController(RecensioneService recensioneService) {
        this.recensioneService = recensioneService;
    }

    @GetMapping("/recensioni")
    public List<Recensione> getAll(){
        return recensioneService.getAll();
    }

    @GetMapping("/recensioni/{id}")
    public Recensione getById(@PathVariable Long id){
        return recensioneService.getById(id);
    }

    @PostMapping("/recensioni")
    public Recensione save(@RequestBody RecensioneDTO recensioneDTO, BindingResult bindingResult){
        if(bindingResult.hasErrors())
            throw new com.accenture.LibreriaRest.exception.BadRequestException(bindingResult.getAllErrors()
                                                        .stream()
                                                        .map(e -> e.getDefaultMessage())
                                                        .collect(Collectors.joining(", "))
                                        );
        return recensioneService.save(recensioneDTO);
    }

    @PutMapping("/recensioni/{id}")
    public Recensione update(@PathVariable Long id, @RequestBody RecensioneDTO recensioneDTO, BindingResult bindingResult){
        if(bindingResult.hasErrors())
            throw new com.accenture.LibreriaRest.exception.BadRequestException(bindingResult.getAllErrors()
                                                        .stream()
                                                        .map(e -> e.getDefaultMessage())
                                                        .collect(Collectors.joining(", "))
                                        );
        return recensioneService.save(recensioneDTO);
    }

    @DeleteMapping("/recensioni/{id}")
    public void delete(@PathVariable Long id){
        recensioneService.delete(id);
    }
}