package model;
import java.util.List;
import java.util.ArrayList;


public class Professore extends Persona {
    private String dipartimento;
    private List<Corso> corsiAssegnati;

    public Professore(String nome, String cognome, String matricola, String dipartimento) {
        super(nome, cognome, matricola);
        this.dipartimento = dipartimento;
        this.corsiAssegnati = new ArrayList<>();
    }

    @Override
    public String getRuolo() { return "Professore"; }

    public void aggiungiCorso(Corso corso) {
        corsiAssegnati.add(corso);
    }

    public void stampaCorsi() {
        System.out.println("=== Corsi di " + getNomeCompleto() + " ===");
        if (corsiAssegnati.isEmpty()) {
            System.out.println("Nessun corso assegnato.");
            return;
        }
        corsiAssegnati.forEach(c ->
                System.out.println("- " + c.getNome() + " (" + c.getCfu() + " CFU)")
        );
    }

    public List<Corso> getCorsiAssegnati() { return corsiAssegnati; }
}