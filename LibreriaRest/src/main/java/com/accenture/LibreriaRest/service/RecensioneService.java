package com.accenture.LibreriaRest.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.accenture.LibreriaRest.dto.RecensioneDTO;
import com.accenture.LibreriaRest.model.Recensione;
import com.accenture.LibreriaRest.repository.RecensioneRepository;

@Service
public class RecensioneService {
    
    private RecensioneRepository recensioneRepo;
    private LibroService libroService;

    public RecensioneService(RecensioneRepository recensioneRepo, LibroService libroService) {
        this.recensioneRepo = recensioneRepo;
        this.libroService = libroService;
    }

    public Recensione getById(Long id){
        return recensioneRepo.findById(id).get();
    }

    public List<Recensione> getAll(){
        return recensioneRepo.findAll();
    }

    public Recensione save(RecensioneDTO recensioneDTO){
        Recensione recensione = new Recensione();

        recensione.setContenuto(recensioneDTO.getContenuto());
        recensione.setDataRecensione(recensioneDTO.getDataRecensione());
        recensione.setLibro(
                libroService.getById(recensioneDTO.getLibroId())  
        );

        return recensioneRepo.save(recensione);
    }

    public Recensione update(Long id, RecensioneDTO recensioneDTO){
        Recensione recensione = recensioneRepo.findById(id).get();

        recensione.setContenuto(recensioneDTO.getContenuto());
        recensione.setDataRecensione(recensioneDTO.getDataRecensione());
        recensione.setLibro(
                libroService.getById(recensioneDTO.getLibroId())  
        );

        return recensioneRepo.save(recensione);
    }

    public void delete(Long id){
        recensioneRepo.deleteById(id);
    }
}
