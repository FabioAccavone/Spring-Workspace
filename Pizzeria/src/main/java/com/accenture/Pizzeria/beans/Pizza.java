package com.accenture.Pizzeria.beans;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "pizze")
public class Pizza extends Prodotto {

    @OneToMany(mappedBy = "pizza")
    private List<Ingrediente> ingredienti;

    @ManyToOne
    @JoinColumn(name = "menu_id")
    private Menu menu;

    public Pizza(String nome, double prezzo, int calorie, List<Ingrediente> ingredienti) {
        super(nome, prezzo, calorie);
        this.ingredienti = ingredienti;
    }

    @Override
    public String toString() {
        return String.format("%s - %.2f euro - %d kcal",
                nome,
                prezzo,
                calorie);
    }
}