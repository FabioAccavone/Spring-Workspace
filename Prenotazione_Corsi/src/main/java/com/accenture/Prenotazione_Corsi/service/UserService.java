package com.accenture.Prenotazione_Corsi.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.accenture.Prenotazione_Corsi.dto.UserDTO;
import com.accenture.Prenotazione_Corsi.enumeration.Ruolo;
import com.accenture.Prenotazione_Corsi.model.User;
import com.accenture.Prenotazione_Corsi.repository.UserRepository;

@Service
public class UserService {
    
    private UserRepository userRepo;

    public UserService(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    public User getById(Long id){
        return userRepo.findById(id).get();
    }

    public User getByUsername(String username){
        return userRepo.findByUsername(username);
    }

    public List<User> getAll(){
        return userRepo.findAll();
    }

    public User update(Long id, UserDTO userDTO){
        User userToUpdate = getById(id);

        userToUpdate.setNome(userDTO.getNome());
        userToUpdate.setCognome(userDTO.getCognome());
        userToUpdate.setUsername(userDTO.getUsername());
        userToUpdate.setPassword(userDTO.getPassword());
        userToUpdate.setEmail(userDTO.getEmail());
        
        return userRepo.save(userToUpdate);
    }

    public User save(UserDTO userDTO){
        User user = new User();

        user.setNome(userDTO.getNome());
        user.setCognome(userDTO.getCognome());
        user.setUsername(userDTO.getUsername());
        user.setPassword(userDTO.getPassword());
        user.setEmail(userDTO.getEmail());
        user.setRuolo(Ruolo.USER);
        
        return userRepo.save(user);
    }

    public void delete(Long id){
        userRepo.deleteById(id);
    }
}
