package com.accenture.Prenotazione_Corsi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.accenture.Prenotazione_Corsi.model.User;


public interface UserRepository extends JpaRepository<User, Long>{
    
    public User findByUsername(String username);
}
