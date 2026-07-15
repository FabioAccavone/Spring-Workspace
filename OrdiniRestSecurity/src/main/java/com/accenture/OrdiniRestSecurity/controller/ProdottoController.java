package com.accenture.OrdiniRestSecurity.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.accenture.OrdiniRestSecurity.dto.ProdottoDTO;
import com.accenture.OrdiniRestSecurity.exception.BadRequestException;
import com.accenture.OrdiniRestSecurity.model.Ordine;
import com.accenture.OrdiniRestSecurity.model.Prodotto;
import com.accenture.OrdiniRestSecurity.service.ProdottoService;

import lombok.RequiredArgsConstructor;

@RestController
@CrossOrigin
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProdottoController {

    private final ProdottoService service;

    @GetMapping
    public List<Prodotto> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Prodotto getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public Prodotto save(@RequestBody @Validated ProdottoDTO dto,
                         BindingResult bindingResult) {

        if (bindingResult.hasErrors()) {

            throw new BadRequestException(
                    bindingResult.getAllErrors()
                            .stream()
                            .map(error -> error.getDefaultMessage())
                            .collect(Collectors.joining(", "))
            );
        }

        return service.save(dto);
    }

    @PutMapping("/{id}")
    public Prodotto update(@PathVariable Long id,
                           @RequestBody @Validated ProdottoDTO dto,
                           BindingResult bindingResult) {

        if (bindingResult.hasErrors()) {

            throw new BadRequestException(
                    bindingResult.getAllErrors()
                            .stream()
                            .map(error -> error.getDefaultMessage())
                            .collect(Collectors.joining(", "))
            );
        }

        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    @GetMapping("/{id}/orders")
    public List<Ordine> getOrdini(@PathVariable Long id) {
        return service.getOrdiniProdotto(id);
    }

}