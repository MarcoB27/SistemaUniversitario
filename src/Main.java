import model.*;
import service.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Universita uni = new Universita("Università degli Studi di Milano");
        Scanner scanner = new Scanner(System.in);

        // Dati di esempio già caricati
        Professore prof1 = new Professore("Mario", "Rossi", "P001", "Informatica");
        uni.aggiungiProfessore(prof1);

        Corso algoritmi = new Corso("Algoritmi", 9, prof1);
        uni.aggiungiCorso(algoritmi);

        Studente mario = new Studente("Luigi", "Verdi", "S001", "Informatica");
        uni.aggiungiStudente(mario);
        algoritmi.iscriviStudente(mario);

        // Menu
        boolean running = true;
        while (running) {
            System.out.println("\n1. Stampa studenti");
            System.out.println("2. Carriera studente");
            System.out.println("3. Registra esame");
            System.out.println("4. Corsi di un professore");
            System.out.println("0. Esci");
            System.out.print("Scelta: ");

            int scelta = scanner.nextInt();
            scanner.nextLine();

            switch (scelta) {
                case 1 -> uni.stampaTuttiStudenti();
                case 2 -> {
                    System.out.print("Matricola studente: ");
                    String mat = scanner.nextLine();
                    Studente s = uni.trovaStudente(mat);
                    if (s != null) s.stampaCarriera();
                    else System.out.println("Studente non trovato.");
                }
                case 3 -> {
                    System.out.print("Matricola studente: ");
                    Studente s = uni.trovaStudente(scanner.nextLine());
                    System.out.print("Voto (18-30): ");
                    int voto = scanner.nextInt(); scanner.nextLine();
                    if (s != null) uni.registraEsame(s, algoritmi, voto);
                }
                case 4 -> {
                    System.out.print("Matricola professore: ");
                    String mat = scanner.nextLine();
                    Professore p = uni.trovaProfessore(mat);
                    if (p != null) p.stampaCorsi();
                    else System.out.println("Professore non trovato.");
                }
                case 0 -> running = false;
                default -> System.out.println("Scelta non valida.");
            }
        }
    }
}