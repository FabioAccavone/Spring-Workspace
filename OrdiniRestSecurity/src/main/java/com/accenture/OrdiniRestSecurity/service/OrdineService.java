package com.accenture.OrdiniRestSecurity.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.accenture.OrdiniRestSecurity.dto.OrdineDTO;
import com.accenture.OrdiniRestSecurity.exception.ProdottoNotFoundException;
import com.accenture.OrdiniRestSecurity.exception.QuantitaInsufficienteException;
import com.accenture.OrdiniRestSecurity.model.Ordine;
import com.accenture.OrdiniRestSecurity.model.Prodotto;
import com.accenture.OrdiniRestSecurity.repository.OrdineRepository;
import com.accenture.OrdiniRestSecurity.repository.ProdottoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrdineService{

    private final OrdineRepository ordineRepository;
    private final ProdottoRepository prodottoRepository;

    public Ordine creaOrdine(OrdineDTO dto) {

        Prodotto prodotto = prodottoRepository.findById(dto.getProdottoId())
                .orElseThrow(() -> new ProdottoNotFoundException("Prodotto non trovato"));

        if(prodotto.getQuantitaDisponibile() < dto.getQuantita()) {
            throw new QuantitaInsufficienteException("Quantità insufficiente");
        }

        prodotto.setQuantitaDisponibile(
                prodotto.getQuantitaDisponibile() - dto.getQuantita());

        prodottoRepository.save(prodotto);

        Ordine ordine = new Ordine();

        ordine.setNomeCliente(dto.getNomeCliente());
        ordine.setDataOrdine(dto.getDataOrdine());
        ordine.setQuantita(dto.getQuantita());
        ordine.setProdotto(prodotto);

        return ordineRepository.save(ordine);
    }


    public List<Ordine> getAll() {
        return ordineRepository.findAll();
    }

}
