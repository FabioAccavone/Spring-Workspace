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

import com.accenture.UniversitaRest.dto.StudenteEsameDTO;
import com.accenture.UniversitaRest.exception.BadRequestException;
import com.accenture.UniversitaRest.model.StudenteEsame;
import com.accenture.UniversitaRest.service.StudenteEsameService;

@RestController
public class StudenteEsameController {
    
    private StudenteEsameService studenteEsameService;

    public StudenteEsameController(StudenteEsameService studenteEsameService) {
        this.studenteEsameService = studenteEsameService;
    }

    @GetMapping("/studentiEsami/{id}")
    public StudenteEsame getById(@PathVariable Long id){
        return studenteEsameService.getById(id);
    }

    @GetMapping("/studentiEsami")
    public List<StudenteEsame> getAll(){
        return studenteEsameService.getAll();
    }

    @PostMapping("/studentiEsami")
    public StudenteEsame save(@RequestBody @Validated StudenteEsameDTO studenteEsameDTO, BindingResult bindingResult){

        if(bindingResult.hasErrors()){
            throw new BadRequestException(bindingResult.getAllErrors()
                                                        .stream()
                                                        .map(e -> e.getDefaultMessage())
                                                        .collect(Collectors.joining(", "))
                                        );         
        }

        return studenteEsameService.save(studenteEsameDTO);
    }

    @PutMapping("/studentiEsami/{id}")
    public StudenteEsame update(@PathVariable Long id, @RequestBody @Validated StudenteEsameDTO studenteEsameDTO, BindingResult bindingResult){
        if(bindingResult.hasErrors()){
            throw new BadRequestException(bindingResult.getAllErrors()
                                                        .stream()
                                                        .map(e -> e.getDefaultMessage())
                                                        .collect(Collectors.joining(", "))
                                        );         
        }
        return studenteEsameService.update(id, studenteEsameDTO);
    }

    @DeleteMapping("/studentiEsami/{id}")
    public void delete(@PathVariable Long id){
        studenteEsameService.delete(id);
    }
}
