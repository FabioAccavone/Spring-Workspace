package com.accenture.OrdiniRestSecurity.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.accenture.OrdiniRestSecurity.dto.OrdineDTO;
import com.accenture.OrdiniRestSecurity.exception.BadRequestException;
import com.accenture.OrdiniRestSecurity.model.Ordine;
import com.accenture.OrdiniRestSecurity.service.OrdineService;

import lombok.RequiredArgsConstructor;

@RestController
@CrossOrigin
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrdineController {

    private final OrdineService service;

    @PostMapping
    public Ordine save(@RequestBody @Validated OrdineDTO dto,
                    BindingResult bindingResult) {

        if (bindingResult.hasErrors()) {

            throw new BadRequestException(
                    bindingResult.getAllErrors()
                            .stream()
                            .map(error -> error.getDefaultMessage())
                            .collect(Collectors.joining(", "))
            );
        }

        return service.creaOrdine(dto);
    }

    @GetMapping
    public List<Ordine> getAll(){

        return service.getAll();
    }

}
