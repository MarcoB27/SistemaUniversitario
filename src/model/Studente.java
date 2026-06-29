package model;
import java.util.List;
import java.util.ArrayList;


public class Studente extends Persona {
    private String corsoDiLaurea;
    private List<Esame> esamiSostenuti;

    public Studente(String nome, String cognome, String matricola, String corsoDiLaurea) {
        super(nome, cognome, matricola);
        this.corsoDiLaurea = corsoDiLaurea;
        this.esamiSostenuti = new ArrayList<>();
    }

    @Override
    public String getRuolo() { return "Studente"; }

    public void aggiungiEsame(Esame esame) {
        esamiSostenuti.add(esame);
    }

    public double calcolaMedia() {
        if (esamiSostenuti.isEmpty()) return 0;
        return esamiSostenuti.stream()
                .mapToInt(Esame::getVoto)
                .average()
                .orElse(0);
    }

    public void stampaCarriera() {
        System.out.println("=== Carriera di " + getNomeCompleto() + " ===");
        if (esamiSostenuti.isEmpty()) {
            System.out.println("Nessun esame sostenuto.");
            return;
        }
        esamiSostenuti.forEach(e ->
                System.out.println("- " + e.getCorso().getNome() + ": " + e.getVoto() + "/30")
        );
        System.out.printf("Media: %.2f%n", calcolaMedia());
    }

    public List<Esame> getEsamiSostenuti() { return esamiSostenuti; }
    public String getCorsoDiLaurea() { return corsoDiLaurea; }
}