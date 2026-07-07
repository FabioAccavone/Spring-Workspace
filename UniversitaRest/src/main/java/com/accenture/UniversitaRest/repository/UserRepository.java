package com.accenture.UniversitaRest.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.accenture.UniversitaRest.model.User;

public interface UserRepository extends JpaRepository<User, Long>{

    public User findByUsername(String username);
}