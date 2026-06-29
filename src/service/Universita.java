package service;

import model.Studente;
import model.Professore;
import model.Esame;
import model.Corso;
import java.util.List;
import java.util.ArrayList;


public class Universita {
    private String nome;
    private List<Studente> studenti = new ArrayList<>();
    private List<Professore> professori = new ArrayList<>();
    private List<Corso> corsi = new ArrayList<>();

    public Universita(String nome) { this.nome = nome; }

    public void aggiungiStudente(Studente s) { studenti.add(s); }
    public void aggiungiProfessore(Professore p) { professori.add(p); }

    public void aggiungiCorso(Corso c) {
        corsi.add(c);
        c.getProfessore().aggiungiCorso(c);
    }

    public void registraEsame(Studente studente, Corso corso, int voto) {
        if (!corso.getStudentiIscritti().contains(studente)) {
            System.out.println("Errore: lo studente non è iscritto al corso.");
            return;
        }
        Esame esame = new Esame(studente, corso, voto);
        studente.aggiungiEsame(esame);
        System.out.println("Esame registrato: " + studente.getNomeCompleto()
                + " - " + corso.getNome() + " - " + voto + "/30");
    }

    public Studente trovaStudente(String matricola) {
        return studenti.stream()
                .filter(s -> s.getMatricola().equals(matricola))
                .findFirst()
                .orElse(null);
    }

    public Professore trovaProfessore(String matricola) {
        return professori.stream()
                .filter(p -> p.getMatricola().equals(matricola))
                .findFirst()
                .orElse(null);
    }

    public void stampaTuttiStudenti() {
        studenti.forEach(s -> System.out.println(s.getMatricola() + " - " + s.getNomeCompleto()));
    }
}