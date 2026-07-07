package com.accenture.LibreriaRest.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.accenture.LibreriaRest.dto.AutoreDTO;
import com.accenture.LibreriaRest.model.Autore;
import com.accenture.LibreriaRest.repository.AutoreRepository;

@Service
public class AutoreService {
    
    private AutoreRepository autoreRepo;

    public AutoreService(AutoreRepository autoreRepo) {
        this.autoreRepo = autoreRepo;
    }

    public Autore getById(Long id){
        return autoreRepo.findById(id).get();
    }
    
    public List<Autore> getAll(){
        return autoreRepo.findAll();
    }

    public List<Autore> getByNomeECognome(String nome, String cognome){
        return autoreRepo.getByNomeAndCognome(nome, cognome);
    }
    public Autore save(AutoreDTO autoredDto){

        Autore autore = new Autore();

        autore.setNome(autoredDto.getNome());
        autore.setCognome(autoredDto.getCognome());

        return autoreRepo.save(autore);
    }

    public Autore update(Long id, AutoreDTO autoredDto){
        Autore autoreToUpdate = autoreRepo.findById(id).get();

        autoreToUpdate.setNome(autoredDto.getNome());
        autoreToUpdate.setCognome(autoredDto.getCognome());

        return autoreRepo.save(autoreToUpdate);
    }

    public void delete(Long id){
        autoreRepo.deleteById(id);
    }
    
}
