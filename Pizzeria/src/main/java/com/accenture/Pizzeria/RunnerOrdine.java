package com.accenture.Pizzeria;

import java.time.LocalTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.accenture.Pizzeria.beans.*;
import com.accenture.Pizzeria.config.TavoloConfig;
import com.accenture.Pizzeria.repository.*;

@Component
public class RunnerOrdine implements CommandLineRunner {

    @Autowired
    private MenuRepository menuRepo;

    @Autowired
    private PizzaRepository pizzaRepo;

    @Autowired
    private IngredienteRepository ingredienteRepo;

    @Autowired
    private BevandaRepository bevandaRepo;

    @Autowired
    private TavoloRepository tavoloRepo;

    @Autowired
    private OrdineRepository ordineRepo;

    @Autowired
    private List<Tavolo> tavoli;

    @Value("${tavolo.coperto}")
    private double coperto;

    @Override
    public void run(String... args) {

        System.out.println("============== CREAZIONE MENU ==============");

        Menu menu = new Menu();

        Ingrediente pomodoro = new Ingrediente("Pomodoro", 1.50, 80);
        Ingrediente mozzarella = new Ingrediente("Mozzarella", 1.50, 80);
        Ingrediente prosciutto = new Ingrediente("Prosciutto", 1.50, 80);
        Ingrediente salame = new Ingrediente("Salame", 1.20, 100);

        Pizza margherita = new Pizza("Margherita", 5.00, 800,
                List.of(pomodoro, mozzarella));

        Pizza prosciuttoPizza = new Pizza("Margherita + Prosciutto", 6.50, 880,
                List.of(pomodoro, mozzarella, prosciutto));

        Pizza salamePizza = new Pizza("Margherita + Salame", 6.20, 900,
                List.of(pomodoro, mozzarella, salame));

        Bevanda cocaCola = new Bevanda("Coca Cola", 2.50, 150);
        Bevanda acqua = new Bevanda("Acqua", 1.00, 0);

        menu.setPizze(List.of(margherita, prosciuttoPizza, salamePizza));
        menu.setIngredienti(List.of(pomodoro, mozzarella, prosciutto, salame));
        menu.setBevande(List.of(cocaCola, acqua));

        margherita.setMenu(menu);
        prosciuttoPizza.setMenu(menu);
        salamePizza.setMenu(menu);

        pomodoro.setMenu(menu);
        mozzarella.setMenu(menu);
        prosciutto.setMenu(menu);
        salame.setMenu(menu);

        cocaCola.setMenu(menu);
        acqua.setMenu(menu);

        menuRepo.save(menu);

        System.out.println("============== TAVOLO ==============");

        // 👉 usa un tavolo già creato da Spring
        Tavolo tavolo = tavoli.get(0); // primo tavolo disponibile
        tavolo.setOccupato(true);

        tavoloRepo.save(tavolo);

        System.out.println("Tavolo assegnato: " + tavolo.getNumTavolo());

        System.out.println("============== ORDINE ==============");

        Ordine ordine = new Ordine();
        ordine.setStato("IN_CORSO");
        ordine.setNumCoperti(2);
        ordine.setOra(LocalTime.now());
        ordine.setTavolo(tavolo);

        RigaOrdine r1 = new RigaOrdine();
        r1.setProdotto(margherita);
        r1.setQuantita(2);
        r1.setOrdine(ordine);

        RigaOrdine r2 = new RigaOrdine();
        r2.setProdotto(cocaCola);
        r2.setQuantita(2);
        r2.setOrdine(ordine);

        RigaOrdine r3 = new RigaOrdine();
        r3.setProdotto(salamePizza);
        r3.setQuantita(1);
        r3.setOrdine(ordine);

        ordine.setRighe(List.of(r1, r2, r3));

        ordineRepo.save(ordine);

        System.out.println("\n============== ORDINE ==============");

        System.out.println("Ordine ID: " + ordine.getId());
        System.out.println("Tavolo: " + tavolo.getNumTavolo());
        System.out.println("Stato: " + ordine.getStato());
        System.out.println("Coperti: " + ordine.getNumCoperti());

        System.out.println("\n--- RIGHE ---");
        ordine.getRighe().forEach(System.out::println);

        System.out.println("\nCoperto: " + tavolo.getCostoCoperto() + " euro");

        System.out.println("\nTOTALE ORDINE: " + ordine.calcolaTotale() + " euro");
    }
}