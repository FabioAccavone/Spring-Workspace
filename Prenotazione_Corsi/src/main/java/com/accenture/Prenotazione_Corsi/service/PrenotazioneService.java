package com.accenture.Prenotazione_Corsi.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.accenture.Prenotazione_Corsi.dto.PrenotazioneDTO;
import com.accenture.Prenotazione_Corsi.model.Prenotazione;
import com.accenture.Prenotazione_Corsi.repository.PrenotazioneRepository;

@Service
public class PrenotazioneService {
    
    private PrenotazioneRepository prenotazioneRepo;
    private CorsoService corsoService;
    private UserService userService;

    public PrenotazioneService(PrenotazioneRepository prenotazioneRepo, CorsoService corsoService,
            UserService userService) {
        this.prenotazioneRepo = prenotazioneRepo;
        this.corsoService = corsoService;
        this.userService = userService;
    }

    public Prenotazione getById(Long id){
        return prenotazioneRepo.findById(id).get();
    } 

    public List<Prenotazione> getAll(){
        return prenotazioneRepo.findAll();
    }

    public Prenotazione save(PrenotazioneDTO prenotazioneDTO){
        Prenotazione prenotazione = new Prenotazione();

        prenotazione.setData(prenotazioneDTO.getData());
        prenotazione.setCorso(corsoService.getById(prenotazioneDTO.getCorsoId()));
        prenotazione.setUser(userService.getById(prenotazioneDTO.getUserId()));

        return prenotazioneRepo.save(prenotazione);
    }

    public Prenotazione update(Long id, PrenotazioneDTO prenotazioneDTO){
        Prenotazione prenotazioneToUpdate = getById(id);

        prenotazioneToUpdate.setData(prenotazioneDTO.getData());
        prenotazioneToUpdate.setCorso(corsoService.getById(prenotazioneDTO.getCorsoId()));
        prenotazioneToUpdate.setUser(userService.getById(prenotazioneDTO.getUserId()));

        return prenotazioneRepo.save(prenotazioneToUpdate);
    }

    public void delete(Long id){
        prenotazioneRepo.deleteById(id);
    }
}
