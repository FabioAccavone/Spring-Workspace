package com.accenture.UniversitaRest.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.accenture.UniversitaRest.dto.StudenteEsameDTO;
import com.accenture.UniversitaRest.model.StudenteEsame;
import com.accenture.UniversitaRest.repository.StudenteEsameRepository;


@Service
public class StudenteEsameService {
    
    private StudenteEsameRepository studenteEsameRepo;
    private StudenteService studenteService;
    private EsameService esameService;

    public StudenteEsameService(StudenteEsameRepository studenteEsameRepo,  
                                    StudenteService studenteService,EsameService esameService) {

        this.studenteEsameRepo = studenteEsameRepo;
        this.studenteService = studenteService;
        this.esameService = esameService;
    }

    public StudenteEsame getById(Long id){
        return studenteEsameRepo.findById(id).get();
    }

    public List<StudenteEsame> getAll(){
        return studenteEsameRepo.findAll();
    }

    public StudenteEsame save(StudenteEsameDTO studenteEsameDTO){
        StudenteEsame studEsame = new StudenteEsame();

        studEsame.setDataEsame(studenteEsameDTO.getDataEsame());
        studEsame.setVoto(studenteEsameDTO.getVoto());
        studEsame.setEsame(esameService.getById(studenteEsameDTO.getEsameId()));
        studEsame.setStudente(studenteService.getByMatricola(studenteEsameDTO.getStudenteId()));

        return studenteEsameRepo.save(studEsame);
    }

    public StudenteEsame update(Long id, StudenteEsameDTO studenteEsameDTO){
        StudenteEsame studEsameToUpdate = studenteEsameRepo.findById(id).get();

        studEsameToUpdate.setDataEsame(studenteEsameDTO.getDataEsame());
        studEsameToUpdate.setVoto(studenteEsameDTO.getVoto());
        //imposto l'esame di StudenteEsame, prima lo recupero con l'EsameService usando l'id presente in studenteEsameDTO 
        studEsameToUpdate.setEsame(esameService.getById(studenteEsameDTO.getEsameId()));
        studEsameToUpdate.setStudente(studenteService.getByMatricola(studenteEsameDTO.getStudenteId()));

        return studenteEsameRepo.save(studEsameToUpdate);
    }

    public void delete(Long id){
        studenteEsameRepo.deleteById(id);
    }
}
