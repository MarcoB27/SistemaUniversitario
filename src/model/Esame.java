package model;
import java.time.LocalDate;

public class Esame {
    private Studente studente;
    private Corso corso;
    private int voto;
    private LocalDate data;

    public Esame(Studente studente, Corso corso, int voto) {
        if (voto < 18 || voto > 30) {
            throw new IllegalArgumentException("Voto non valido: deve essere tra 18 e 30");
        }
        this.studente = studente;
        this.corso = corso;
        this.voto = voto;
        this.data = LocalDate.now();
    }

    public int getVoto() { return voto; }
    public Corso getCorso() { return corso; }
    public Studente getStudente() { return studente; }
    public LocalDate getData() { return data; }
}