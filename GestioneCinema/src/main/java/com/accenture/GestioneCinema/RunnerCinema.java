package com.accenture.GestioneCinema;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.accenture.GestioneCinema.entity.*;
import com.accenture.GestioneCinema.repository.*;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class RunnerCinema implements CommandLineRunner {

    private final FilmRepository filmRepository;
    private final RegistaRepository registaRepository;
    private final SalaRepository salaRepository;
    private final ProiezioneRepository proiezioneRepository;

    @Override
    public void run(String... args) throws Exception {

        // =========================
        // CREAZIONE REGISTI
        // =========================
        Regista r1 = new Regista();
        r1.setNome("Steven");
        r1.setCognome("Spielberg");
        r1.setNazionalita("USA");

        Regista r2 = new Regista();
        r2.setNome("Christopher");
        r2.setCognome("Nolan");
        r2.setNazionalita("UK");

        Regista r3 = new Regista();
        r3.setNome("Martin");
        r3.setCognome("Scorsese");
        r3.setNazionalita("USA");

        registaRepository.saveAll(List.of(r1, r2, r3));

        // =========================
        // CREAZIONE FILM
        // =========================
        Film f1 = new Film();
        f1.setTitolo("Inception");
        f1.setGenere(Genere.FANTASCIENZA);
        f1.setDurata(148);
        f1.setAnnoUscita(2010);
        f1.setRegista(r2);

        Film f2 = new Film();
        f2.setTitolo("Jurassic Park");
        f2.setGenere(Genere.AVVENTURA);
        f2.setDurata(127);
        f2.setAnnoUscita(1993);
        f2.setRegista(r1);

        Film f3 = new Film();
        f3.setTitolo("The Wolf of Wall Street");
        f3.setGenere(Genere.DRAMMATICO);
        f3.setDurata(180);
        f3.setAnnoUscita(2013);
        f3.setRegista(r3);

        Film f4 = new Film();
        f4.setTitolo("Interstellar");
        f4.setGenere(Genere.FANTASCIENZA);
        f4.setDurata(169);
        f4.setAnnoUscita(2014);
        f4.setRegista(r2);

        Film f5 = new Film();
        f5.setTitolo("Catch Me If You Can");
        f5.setGenere(Genere.DRAMMATICO);
        f5.setDurata(141);
        f5.setAnnoUscita(2002);
        f5.setRegista(r1);

        Film f6 = new Film();
        f6.setTitolo("Shutter Island");
        f6.setGenere(Genere.THRILLER);
        f6.setDurata(138);
        f6.setAnnoUscita(2010);
        f6.setRegista(r3);

        filmRepository.saveAll(List.of(f1, f2, f3, f4, f5, f6));

        // =========================
        // CREAZIONE SALE
        // =========================
        Sala s1 = new Sala();
        s1.setNomeSala("Sala 1");
        s1.setCapienza(100);

        Sala s2 = new Sala();
        s2.setNomeSala("Sala 2");
        s2.setCapienza(80);

        Sala s3 = new Sala();
        s3.setNomeSala("Sala VIP");
        s3.setCapienza(50);

        salaRepository.saveAll(List.of(s1, s2, s3));

        // =========================
        // CREAZIONE PROIEZIONI (8)
        // =========================
        Proiezione p1 = new Proiezione();
        p1.setData(LocalDate.now());
        p1.setOrario(LocalTime.of(18, 0));
        p1.setPostiDisponibili(100);
        p1.setFilm(f1);
        p1.setSala(s1);

        Proiezione p2 = new Proiezione();
        p2.setData(LocalDate.now());
        p2.setOrario(LocalTime.of(21, 0));
        p2.setPostiDisponibili(80);
        p2.setFilm(f1);
        p2.setSala(s2);

        Proiezione p3 = new Proiezione();
        p3.setData(LocalDate.now());
        p3.setOrario(LocalTime.of(20, 0));
        p3.setPostiDisponibili(50);
        p3.setFilm(f2);
        p3.setSala(s3);

        Proiezione p4 = new Proiezione();
        p4.setData(LocalDate.now().plusDays(1));
        p4.setOrario(LocalTime.of(19, 0));
        p4.setPostiDisponibili(100);
        p4.setFilm(f3);
        p4.setSala(s1);

        Proiezione p5 = new Proiezione();
        p5.setData(LocalDate.now().plusDays(1));
        p5.setOrario(LocalTime.of(22, 0));
        p5.setPostiDisponibili(80);
        p5.setFilm(f4);
        p5.setSala(s2);

        Proiezione p6 = new Proiezione();
        p6.setData(LocalDate.now().plusDays(2));
        p6.setOrario(LocalTime.of(18, 30));
        p6.setPostiDisponibili(50);
        p6.setFilm(f5);
        p6.setSala(s3);

        Proiezione p7 = new Proiezione();
        p7.setData(LocalDate.now().plusDays(2));
        p7.setOrario(LocalTime.of(21, 30));
        p7.setPostiDisponibili(100);
        p7.setFilm(f6);
        p7.setSala(s1);

        Proiezione p8 = new Proiezione();
        p8.setData(LocalDate.now().plusDays(3));
        p8.setOrario(LocalTime.of(20, 30));
        p8.setPostiDisponibili(80);
        p8.setFilm(f2);
        p8.setSala(s2);

        proiezioneRepository.saveAll(List.of(p1, p2, p3, p4, p5, p6, p7, p8));

        // =========================
        // LETTURA
        // =========================
        System.out.println("\n--- FILM ---");
        filmRepository.findAll().forEach(System.out::println);

        System.out.println("\n--- REGISTI ---");
        registaRepository.findAll().forEach(System.out::println);

        System.out.println("\n--- SALE ---");
        salaRepository.findAll().forEach(System.out::println);

        System.out.println("\n--- PROIEZIONI ---");
        proiezioneRepository.findAll().forEach(System.out::println);

        // =========================
        // AGGIORNAMENTI
        // =========================

        // cambiare regista di un film
        f1.setRegista(r1);
        filmRepository.save(f1);

        // modificare capienza sala
        s1.setCapienza(120);
        salaRepository.save(s1);

        // diminuire posti disponibili (prenotazione)
        p1.setPostiDisponibili(p1.getPostiDisponibili() - 2);
        proiezioneRepository.save(p1);

        // =========================
        // ELIMINAZIONI
        // =========================

        // eliminare una proiezione
        proiezioneRepository.delete(p8);

        // eliminare film senza proiezioni
        List<Proiezione> proiezioniFilm = proiezioneRepository.findByFilm(f6);
        proiezioneRepository.deleteAll(proiezioniFilm);

        filmRepository.delete(f6);

        System.out.println("\n============================");
        System.out.println("STATO DOPO ELIMINAZIONI");
        System.out.println("============================");

        System.out.println("\nFilm:");
        filmRepository.findAll().forEach(System.out::println);

        System.out.println("\nProiezioni:");
        proiezioneRepository.findAll().forEach(System.out::println);

        // =========================
        // 🔍 QUERY JPQL
        // =========================

        System.out.println("\n--- FILM per regista ---");
        filmRepository.findFilmByRegista(r1).forEach(System.out::println);

        System.out.println("\n--- SALE per film ---");
        salaRepository.findByFilm(f1).forEach(System.out::println);

        System.out.println("\n--- PROIEZIONI ordinate ---");
        proiezioneRepository.findByFilmOrderByData(f1)
                .forEach(System.out::println);
    }
}