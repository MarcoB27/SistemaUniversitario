package model;
import java.util.List;
import java.util.ArrayList;


public class Corso {
    private String nome;
    private int cfu;
    private Professore professore;
    private List<Studente> studentiIscritti;

    public Corso(String nome, int cfu, Professore professore) {
        this.nome = nome;
        this.cfu = cfu;
        this.professore = professore;
        this.studentiIscritti = new ArrayList<>();
    }

    public void iscriviStudente(Studente studente) {
        if (!studentiIscritti.contains(studente)) {
            studentiIscritti.add(studente);
            System.out.println(studente.getNomeCompleto() + " iscritto a " + nome);
        } else {
            System.out.println("Studente già iscritto.");
        }
    }

    public void stampaIscritti() {
        System.out.println("=== Iscritti a " + nome + " ===");
        studentiIscritti.forEach(s -> System.out.println("- " + s.getNomeCompleto()));
    }

    public String getNome() { return nome; }
    public int getCfu() { return cfu; }
    public Professore getProfessore() { return professore; }
    public List<Studente> getStudentiIscritti() { return studentiIscritti; }
}