package com.accenture.PrimoProgettoSpring.config;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.PropertySource;

import com.accenture.PrimoProgettoSpring.beans.Persona;

@Configuration
@PropertySource(value = "application.properties")
public class AppConfig {
    
    @Bean(name = "Mario")
    @Primary
    public Persona getPersona(@Value("${persona.nome}") String nome){

        Persona p = new Persona();

        p.setNome(nome);
        p.setCognome("Rossi");
        p.setIndirizzo("Via Roma");
        p.setDataNascita(LocalDate.of(2002, 10, 14));

        return p;
    }

    @Bean(name = "Andrea")
    public Persona getPersona2(){

        Persona p = new Persona();

        p.setNome("Andrea");
        p.setCognome("Burgundi");
        p.setIndirizzo("Via Catanzaro");
        p.setDataNascita(LocalDate.of(2002, 10, 31));

        return p;
    }
}
