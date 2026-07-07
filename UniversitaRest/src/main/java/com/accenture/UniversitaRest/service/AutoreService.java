package com.accenture.UniversitaRest.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.accenture.UniversitaRest.dto.AutoreDTO;
import com.accenture.UniversitaRest.model.Autore;
import com.accenture.UniversitaRest.repository.AutoreRepository;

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

    public Autore save(AutoreDTO autoredDto){

        Autore autore = new Autore();

        autore.setNome(autoredDto.getNome());
        autore.setCognome(autoredDto.getCognome());
        autore.setDataNascita(autoredDto.getDataNascita());
        autore.setCitta(autoredDto.getCitta());

        return autoreRepo.save(autore);
    }

    public Autore update(Long id, AutoreDTO autoredDto){
        Autore autoreToUpdate = autoreRepo.findById(id).get();

        autoreToUpdate.setNome(autoredDto.getNome());
        autoreToUpdate.setCognome(autoredDto.getCognome());
        autoreToUpdate.setDataNascita(autoredDto.getDataNascita());
        autoreToUpdate.setCitta(autoredDto.getCitta());

        return autoreRepo.save(autoreToUpdate);
    }

    public void delete(Long id){
        autoreRepo.deleteById(id);
    }
}
