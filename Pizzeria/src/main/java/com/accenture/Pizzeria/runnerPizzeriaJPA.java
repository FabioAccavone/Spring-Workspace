/* package com.accenture.Pizzeria;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.accenture.Pizzeria.beans.Menu;
import com.accenture.Pizzeria.beans.Pizza;
import com.accenture.Pizzeria.beans.Bevanda;
import com.accenture.Pizzeria.beans.Ingrediente;

import com.accenture.Pizzeria.repository.MenuRepository;
import com.accenture.Pizzeria.repository.PizzaRepository;
import com.accenture.Pizzeria.repository.IngredienteRepository;
import com.accenture.Pizzeria.repository.BevandaRepository;

@Component
public class runnerPizzeriaJPA implements CommandLineRunner {

    @Autowired
    private MenuRepository menuRepo;

    @Autowired
    private PizzaRepository pizzaRepo;

    @Autowired
    private IngredienteRepository ingredienteRepo;

    @Autowired
    private BevandaRepository bevandaRepo;

    @Override
    public void run(String... args) {

        System.out.println("============== CREAZIONE DATI ==============");

        // =========================
        // MENU
        // =========================
        Menu menu = new Menu();

        // =========================
        // INGREDIENTI
        // =========================
        Ingrediente pomodoro = new Ingrediente("Pomodoro", 1.50, 80);
        Ingrediente mozzarella = new Ingrediente("Mozzarella", 1.50, 80);
        Ingrediente prosciutto = new Ingrediente("Prosciutto", 1.50, 80);
        Ingrediente salame = new Ingrediente("Salame", 1.20, 100);

        // =========================
        // PIZZE
        // =========================
        Pizza margherita = new Pizza("Margherita", 5.00, 600,
                List.of(pomodoro, mozzarella));

        Pizza prosciuttoPizza = new Pizza("Margherita + Prosciutto", 6.50, 880,
                List.of(pomodoro, mozzarella, prosciutto));

        Pizza salamePizza = new Pizza("Margherita + Salame", 6.20, 900,
                List.of(pomodoro, mozzarella, salame));

        // =========================
        // BEVANDE
        // =========================
        Bevanda cocaCola = new Bevanda("Coca Cola", 2.50, 150);
        Bevanda acqua = new Bevanda("Acqua", 1.00, 0);

        // =========================
        // COLLEGAMENTI
        // =========================
        margherita.setMenu(menu);
        prosciuttoPizza.setMenu(menu);
        salamePizza.setMenu(menu);

        pomodoro.setMenu(menu);
        mozzarella.setMenu(menu);
        prosciutto.setMenu(menu);
        salame.setMenu(menu);

        cocaCola.setMenu(menu);
        acqua.setMenu(menu);

        pomodoro.setPizza(margherita);
        mozzarella.setPizza(margherita);
        prosciutto.setPizza(prosciuttoPizza);
        salame.setPizza(salamePizza);

        // =========================
        // LISTE MENU
        // =========================
        menu.setPizze(List.of(margherita, prosciuttoPizza, salamePizza));
        menu.setIngredienti(List.of(pomodoro, mozzarella, prosciutto, salame));
        menu.setBevande(List.of(cocaCola, acqua));

        // =========================
        // SALVATAGGIO
        // =========================
        System.out.println("============== SALVATAGGIO ==============");
        menuRepo.save(menu);
        System.out.println("SALVATO TUTTO!");

        // =========================================================
        //                      QUERY TEST
        // =========================================================

        System.out.println("\n============== PIZZE QUERY ==============");

        pizzaRepo.findByCalorieGreaterThan(700)
                .forEach(p -> System.out.println("calorie > 700: " + p));

        pizzaRepo.findByPrezzoLessThan(6.00)
                .forEach(p -> System.out.println("prezzo < 6: " + p));

        pizzaRepo.searchByNome("Margherita")
                .forEach(p -> System.out.println("search nome: " + p));

        pizzaRepo.findAllOrderByPrezzoDesc()
                .forEach(p -> System.out.println("order prezzo DESC: " + p));

        System.out.println("\n============== BEVANDE QUERY ==============");

        bevandaRepo.findByPrezzoLessThan(2.0)
                .forEach(b -> System.out.println("prezzo < 2: " + b));

        bevandaRepo.findByCalorieLessThan(100)
                .forEach(b -> System.out.println("calorie < 100: " + b));

        bevandaRepo.searchByNome("Coca")
                .forEach(b -> System.out.println("search nome: " + b));

        bevandaRepo.orderByCalorieDesc()
                .forEach(b -> System.out.println("order calorie DESC: " + b));

        System.out.println("\n============== INGREDIENTI QUERY ==============");

        ingredienteRepo.findByPrezzoLessThan(2.0)
                .forEach(i -> System.out.println("prezzo < 2: " + i));

        ingredienteRepo.findByCalorieGreaterThan(80)
                .forEach(i -> System.out.println("calorie > 80: " + i));

        ingredienteRepo.searchByNome("Mozz")
                .forEach(i -> System.out.println("search nome: " + i));

        ingredienteRepo.orderByPrezzoAsc()
                .forEach(i -> System.out.println("order prezzo ASC: " + i));

        System.out.println("\n============== MENU QUERY ==============");

        // 1. Menu che contiene una pizza con nome "Margherita"
        menuRepo.findByPizzeNome("Margherita")
                .forEach(m -> {
                System.out.println("MENU con pizza Margherita - ID: " + m.getId());

                m.getPizze().forEach(p ->
                        System.out.println("  PIZZA: " + p.getNome() +
                                " | €" + p.getPrezzo() +
                                " | kcal " + p.getCalorie())
                );
                });


        // 2. Menu con media prezzo pizze > 5.5
        menuRepo.findMenuWithPizzaAvgPriceGreaterThan(5.5)
                .forEach(m -> {
                System.out.println("\nMENU con prezzo medio pizze > 5.5 - ID: " + m.getId());

                m.getPizze().forEach(p ->
                        System.out.println("  PIZZA: " + p.getNome() +
                                " | €" + p.getPrezzo())
                );
                });


        // 3. Menu con pizze ad alta caloricità (>800)
        menuRepo.findMenuWithPizzaHighCalories(800)
                .forEach(m -> {
                System.out.println("\nMENU con pizza > 800 kcal - ID: " + m.getId());

                m.getPizze().stream()
                        .filter(p -> p.getCalorie() > 800)
                        .forEach(p ->
                                System.out.println("  PIZZA: " + p.getNome() +
                                        " | kcal " + p.getCalorie())
                        );
              });
        }
} */