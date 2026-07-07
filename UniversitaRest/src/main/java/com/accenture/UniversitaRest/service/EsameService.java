package com.accenture.UniversitaRest.service;

import java.util.List;

import org.springframework.stereotype.Service;
import com.accenture.UniversitaRest.dto.EsameDTO;
import com.accenture.UniversitaRest.model.Esame;

import com.accenture.UniversitaRest.repository.EsameRepository;

@Service
public class EsameService {
    
    private EsameRepository esameRepo;

    public EsameService(EsameRepository esameRepo){
        this.esameRepo = esameRepo;
    }

    public Esame getById(Long id){
        return esameRepo.findById(id).get();
    }

    public List<Esame> getAll(){
        return esameRepo.findAll();
    }

    public Esame save(EsameDTO esameDTO){
        Esame esame = new Esame();

        esame.setNome(esameDTO.getNome());
        esame.setAula(esameDTO.getAula());
        return esameRepo.save(esame);
    }
    
    public Esame update(Long id, EsameDTO esameDTO){
        Esame esameToUpdate = esameRepo.findById(id).get();

        esameToUpdate.setNome(esameDTO.getNome());
        esameToUpdate.setAula(esameDTO.getAula());

        return esameRepo.save(esameToUpdate);
    }

    public void delete(Long id){
        esameRepo.deleteById(id);
    }
}
