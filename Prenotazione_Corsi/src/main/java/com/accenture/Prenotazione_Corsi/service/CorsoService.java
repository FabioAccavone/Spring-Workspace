package com.accenture.Prenotazione_Corsi.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.accenture.Prenotazione_Corsi.dto.CorsoDTO;
import com.accenture.Prenotazione_Corsi.model.Corso;
import com.accenture.Prenotazione_Corsi.repository.CorsoRepository;

@Service
public class CorsoService {
    
    private CorsoRepository corsoRepo;

    public CorsoService(CorsoRepository corsoRepository){
        this.corsoRepo = corsoRepository;
    }

    public Corso getById(Long id){
        return corsoRepo.findById(id).get();
    }

    public List<Corso> getAll(){
        return corsoRepo.findAll();
    }

    public Corso save(CorsoDTO corsoDTO){
        Corso corso = new Corso();

        corso.setTitolo(corsoDTO.getTitolo());
        corso.setDescrizione(corsoDTO.getDescrizione());
        corso.setDocente(corsoDTO.getDocente());
        corso.setDisponibile(corsoDTO.isDisponibile());
        
        return corsoRepo.save(corso);
    }

    public Corso update(Long id, CorsoDTO corsoDTO){
        Corso corsoToUpdate = getById(id);

        corsoToUpdate.setTitolo(corsoDTO.getTitolo());
        corsoToUpdate.setDescrizione(corsoDTO.getDescrizione());
        corsoToUpdate.setDocente(corsoDTO.getDocente());
        corsoToUpdate.setDisponibile(corsoDTO.isDisponibile());
        
        return corsoRepo.save(corsoToUpdate);
    }

    public void delete(Long id){
        corsoRepo.deleteById(id);
    }
}
