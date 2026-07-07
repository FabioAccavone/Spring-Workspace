package com.accenture.Pizzeria.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.accenture.Pizzeria.beans.Bevanda;
import com.accenture.Pizzeria.beans.Ingrediente;
import com.accenture.Pizzeria.beans.Pizza;

import java.util.List;

@Configuration
public class MenuConfig {

    @Bean
    public Ingrediente prosciutto() {
        return new Ingrediente("Prosciutto", 1.50, 80);
    }

    @Bean
    public Ingrediente pomodoro() {
        return new Ingrediente("Pomodoro", 1.50, 80);
    }

    @Bean
    public Ingrediente mozzarella() {
        return new Ingrediente("Mozzarella", 1.50, 80);
    }

    @Bean
    public Ingrediente salame() {
        return new Ingrediente("Salame", 1.20, 100);
    }

    @Bean
    public Pizza margherita() {
        return new Pizza("Margherita", 5.00, 800, List.of(pomodoro(), mozzarella()));
    }

    @Bean
    public Pizza prosciuttoPizza() {

        Pizza p = new Pizza("Margherita + Prosciutto", 5.00, 800, 
                            List.of(pomodoro(), mozzarella(), prosciutto()));
        return p;
    }

    @Bean
    public Pizza salamePizza() {

        Pizza p = new Pizza("Margherita + Salame", 5.00, 800,
                    List.of(pomodoro(), mozzarella(), salame()));
        return p;
    }

    @Bean
    public Bevanda cocaCola() {
        return new Bevanda("Coca Cola", 2.50, 150);
    }

    @Bean
    public Bevanda acqua() {
        return new Bevanda("Acqua", 1.00, 0);
    }

    //CREAZIONE TAVOLI
    
}
