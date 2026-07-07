package com.accenture.PrimoProgettoSpring;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.accenture.PrimoProgettoSpring.beans.Computer;
import com.accenture.PrimoProgettoSpring.beans.Persona;
import com.accenture.PrimoProgettoSpring.repository.ComputerRepository;
import com.accenture.PrimoProgettoSpring.repository.PersonaRepository;

@Component
public class provaRunner implements CommandLineRunner{
    
	@Autowired
	private Persona p1;

	@Autowired
	private Computer computer;

	@Autowired
	private PersonaRepository personaRepository;

	@Autowired
	private ComputerRepository computerRepository;

    @Override
    public void run(String... args) throws Exception {

		System.out.println(p1);
		System.out.println(computer);
		personaRepository.save(p1);

/* 		System.out.println("Num. Persone: " + personaRepository.count());

		System.out.println(personaRepository.findById(1L).get());
		personaRepository.findByNome("Mario").forEach(System.out::println);

		personaRepository.findByNomeLike("%a").forEach(System.out::println); */

		computer.setPersona(p1);

		computerRepository.save(computer);

		System.out.println(computerRepository.findAll());
    }
}
