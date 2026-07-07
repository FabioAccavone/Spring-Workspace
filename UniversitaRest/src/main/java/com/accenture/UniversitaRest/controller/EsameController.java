package com.accenture.UniversitaRest.controller;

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

import com.accenture.UniversitaRest.dto.EsameDTO;
import com.accenture.UniversitaRest.exception.BadRequestException;
import com.accenture.UniversitaRest.model.Esame;
import com.accenture.UniversitaRest.service.EsameService;

@RestController
public class EsameController {
    
    EsameService esameService;

    public EsameController(EsameService esameService) {
        this.esameService = esameService;
    }

    @GetMapping("/esami/{id}")
    public Esame getById(@PathVariable Long id){
        return esameService.getById(id);
    }

    @GetMapping("/esami")
    public List<Esame> getAll(){
        return esameService.getAll();
    }

    @PostMapping("/esami")
    public Esame save(@RequestBody @Validated EsameDTO esamedDto, BindingResult bindingResult){
        if(bindingResult.hasErrors()){

            throw new BadRequestException(bindingResult.getAllErrors()
                                                        .stream()
                                                        .map(e -> e.getDefaultMessage())
                                                        .collect(Collectors.joining(", "))
                                        );
        }
        return esameService.save(esamedDto);
    }

    @PutMapping("/esami/{id}")
    public Esame update(@PathVariable Long id, @RequestBody @Validated EsameDTO esameDTO, BindingResult bindingResult){
        if(bindingResult.hasErrors()){
            throw new BadRequestException(bindingResult.getAllErrors()
                                                        .stream()
                                                        .map(e -> e.getDefaultMessage())
                                                        .collect(Collectors.joining(", "))
                                        );                                       
        }
        return esameService.update(id, esameDTO);
    }

    @DeleteMapping("/esami/{id}")
    public void delete(@PathVariable Long id){
        esameService.delete(id);
    }
}
