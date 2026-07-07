package com.accenture.UniversitaRest.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.accenture.UniversitaRest.dto.StudenteDTO;
import com.accenture.UniversitaRest.model.Studente;
import com.accenture.UniversitaRest.repository.StudenteRepository;

@Service
public class StudenteService {
    
    @Autowired
    private StudenteRepository studenteRepo;

    public Studente save(StudenteDTO studenteDTO){

        return studenteRepo.save(this.dtoToEntity(studenteDTO));
    }

    public Studente update(Integer matricola, StudenteDTO studenteDTO){
        
        Studente sToUpdate = studenteRepo.findById(matricola).get();

        sToUpdate.setNome(studenteDTO.getNome());
        sToUpdate.setCognome(studenteDTO.getCognome());
        sToUpdate.setCitta(studenteDTO.getCitta());
        sToUpdate.setDataNascita(studenteDTO.getDataNascita());

        return studenteRepo.save(sToUpdate);
    }

    public void delete(Integer matricola){
        studenteRepo.deleteById(matricola);
    }

    public Studente getByMatricola(Integer matricola){
        return studenteRepo.findById(matricola).get();
    }

    public List<Studente> getAll(){
        return studenteRepo.findAll();
    }

    //Converte il DTO nell'entità che andrà salvata nel DB
    private Studente dtoToEntity(StudenteDTO studenteDTO){
        
        Studente s = new Studente();

        s.setNome(studenteDTO.getNome());
        s.setCognome(studenteDTO.getCognome());
        s.setCitta(studenteDTO.getCitta());
        s.setDataNascita(studenteDTO.getDataNascita());

        return s;
    }
}
