package com.accenture.Pizzeria.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.accenture.Pizzeria.beans.Tavolo;

@Configuration
public class TavoloConfig {

    @Value("${tavolo.coperto}")
    private double coperto;

    private Tavolo build(int posti) {
        Tavolo t = new Tavolo(posti);
        t.setCostoCoperto(coperto);
        t.setOccupato(false);
        return t;
    }

    @Bean
    public Tavolo tavolo1() {
        return build(4);
    }

    @Bean
    public Tavolo tavolo2() {
        return build(2);
    }

    @Bean
    public Tavolo tavolo3() {
        return build(6);
    }

    @Bean
    public Tavolo tavolo4() {
        return build(8);
    }

    @Bean
    public Tavolo tavolo5() {
        return build(4);
    }
}