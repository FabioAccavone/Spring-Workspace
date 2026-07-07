package com.accenture.Pizzeria.beans;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
@Table(name = "menu")
public class Menu {

    @Id
    @GeneratedValue
    private long id;   
     
    @OneToMany(mappedBy = "menu", cascade = CascadeType.ALL)
    private List<Pizza> pizze;

    @OneToMany(mappedBy = "menu", cascade = CascadeType.ALL)
    private List<Ingrediente> ingredienti;

    @OneToMany(mappedBy = "menu", cascade = CascadeType.ALL)
    private List<Bevanda> bevande;

    public void stampaMenu() {

        System.out.println("============== MENU ==============\n");

        // ===== PIZZE =====
        System.out.println("PIZZE\n");
        System.out.printf("%-30s %-15s %-10s%n", "NOME", "PREZZO", "CALORIE");
        System.out.println("------------------------------------------------------");

        pizze.forEach(p ->
                System.out.printf("%-30s %-15s %-10d%n",
                        p.getNome(),
                        String.format("%.2f euro", p.getPrezzo()),
                        p.getCalorie()
                )
        );

        System.out.println();

        // ===== INGREDIENTI =====
        System.out.println("INGREDIENTI\n");
        System.out.printf("%-30s %-15s %-10s%n", "NOME", "PREZZO", "CALORIE");
        System.out.println("------------------------------------------------------");

        ingredienti.forEach(i ->
                System.out.printf("%-30s %-15s %-10d%n",
                        i.getNome(),
                        String.format("%.2f euro", i.getPrezzo()),
                        i.getCalorie()
                )
        );

        System.out.println();

        // ===== BEVANDE =====
        System.out.println("BEVANDE\n");
        System.out.printf("%-30s %-15s %-10s%n", "NOME", "PREZZO", "CALORIE");
        System.out.println("------------------------------------------------------");

        bevande.forEach(b ->
                System.out.printf("%-30s %-15s %-10d%n",
                        b.getNome(),
                        String.format("%.2f euro", b.getPrezzo()),
                        b.getCalorie()
                )
        );
    }
}