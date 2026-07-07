package com.accenture.UniversitaRest.controller;

import java.util.List;
import java.util.stream.Collectors;

import com.accenture.UniversitaRest.exception.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.accenture.UniversitaRest.dto.StudenteDTO;
import com.accenture.UniversitaRest.model.Studente;
import com.accenture.UniversitaRest.service.StudenteService;

@RestController
public class StudenteController {
    
    @Autowired
    private StudenteService studenteService;

    @PostMapping("/studenti")
    public Studente save(@RequestBody @Validated StudenteDTO studenteDTO, BindingResult bindingResult) throws BadRequestException{
        if(bindingResult.hasErrors()){

            throw new BadRequestException(bindingResult.getAllErrors()
                                                        .stream()
                                                        .map(e -> e.getDefaultMessage())
                                                        .collect(Collectors.joining(", "))
                                        );
        }
        return studenteService.save(studenteDTO);
    }

    @PutMapping("/studenti/{matricola}")
    public Studente update(@PathVariable Integer matricola,@RequestBody @Validated StudenteDTO studenteDTO, BindingResult bindingResult) throws BadRequestException{
        if(bindingResult.hasErrors()){

            throw new BadRequestException(bindingResult.getAllErrors()
                                                        .stream()
                                                        .map(e -> e.getDefaultMessage())
                                                        .collect(Collectors.joining(", "))
                                        );
        }
        return studenteService.update(matricola, studenteDTO);
    }

    @DeleteMapping("studenti/{matricola}")
    public void delete(@PathVariable Integer matricola){
        studenteService.delete(matricola);
    }

    @GetMapping("/studenti/{matricola}")
    public Studente getByMatricola(@PathVariable Integer matricola){
        return studenteService.getByMatricola(matricola);
    }

    @GetMapping("/studenti")
    public List<Studente> getAll(){
        return studenteService.getAll();
    }
}
