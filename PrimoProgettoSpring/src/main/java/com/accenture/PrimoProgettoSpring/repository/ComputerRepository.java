package com.accenture.PrimoProgettoSpring.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.accenture.PrimoProgettoSpring.beans.Computer;

public interface ComputerRepository extends JpaRepository<Computer, Long>{
    
}
