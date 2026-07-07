package com.accenture.LibreriaRest.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.accenture.LibreriaRest.dto.LibroDTO;
import com.accenture.LibreriaRest.model.Libro;
import com.accenture.LibreriaRest.repository.LibroRepository;

@Service
public class LibroService {
    
    private LibroRepository libroRepo;
    private AutoreService autoreService;

    public LibroService(LibroRepository libroRepo, AutoreService autoreService) {
        this.libroRepo = libroRepo;
        this.autoreService = autoreService;
    }

    public Libro getById(Long id){
        return libroRepo.findById(id).get();
    }

    public List<Libro> getAll(){
        return libroRepo.findAll();
    }

    public List<Libro> getByTitolo(String titolo){
        return libroRepo.findByTitolo(titolo);
    }

    public Libro save(LibroDTO libroDTO){
        Libro libro = new Libro();

        libro.setTitolo(libroDTO.getTitolo());
        libro.setAnnoPubblicazione(libroDTO.getAnnoPubblicazione());
        libro.setAutore(
                autoreService.getById(libroDTO.getAutoreId())
        );

        return libroRepo.save(libro);
    }

    public Libro update(Long id, LibroDTO libroDTO){
        Libro libroToUpdate = libroRepo.findById(id).get();

        libroToUpdate.setTitolo(libroDTO.getTitolo());
        libroToUpdate.setAnnoPubblicazione(libroDTO.getAnnoPubblicazione());
        libroToUpdate.setAutore(
                autoreService.getById(libroDTO.getAutoreId())
        );

        return libroRepo.save(libroToUpdate);
    }

    public void delete(Long id){
        libroRepo.deleteById(id);
    }
}
