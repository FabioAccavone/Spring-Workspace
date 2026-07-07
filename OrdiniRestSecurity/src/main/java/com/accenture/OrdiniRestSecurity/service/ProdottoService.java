package com.accenture.OrdiniRestSecurity.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.accenture.OrdiniRestSecurity.dto.ProdottoDTO;
import com.accenture.OrdiniRestSecurity.exception.ProdottoNotFoundException;
import com.accenture.OrdiniRestSecurity.model.Ordine;
import com.accenture.OrdiniRestSecurity.model.Prodotto;
import com.accenture.OrdiniRestSecurity.repository.ProdottoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProdottoService{

    private final ProdottoRepository prodottoRepository;


    public List<Prodotto> getAll() {
        return prodottoRepository.findAll();
    }


    public Prodotto getById(Long id) {
        return prodottoRepository.findById(id)
                .orElseThrow(() -> new ProdottoNotFoundException("Prodotto non trovato"));
    }


    public Prodotto save(ProdottoDTO dto) {

        Prodotto p = new Prodotto();

        p.setNome(dto.getNome());
        p.setDescrizione(dto.getDescrizione());
        p.setPrezzo(dto.getPrezzo());
        p.setQuantitaDisponibile(dto.getQuantitaDisponibile());

        return prodottoRepository.save(p);
    }

    public Prodotto update(Long id, ProdottoDTO dto) {

        Prodotto p = getById(id);

        p.setNome(dto.getNome());
        p.setDescrizione(dto.getDescrizione());
        p.setPrezzo(dto.getPrezzo());
        p.setQuantitaDisponibile(dto.getQuantitaDisponibile());

        return prodottoRepository.save(p);
    }

    public void delete(Long id) {

        getById(id);

        prodottoRepository.deleteById(id);
    }

    public List<Ordine> getOrdiniProdotto(Long id) {

        return getById(id).getOrdini();
    }

}