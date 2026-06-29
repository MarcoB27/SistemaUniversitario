package model;
public abstract class Persona {
    private String nome;
    private String cognome;
    private String matricola;

    public Persona(String nome, String cognome, String matricola) {
        this.nome = nome;
        this.cognome = cognome;
        this.matricola = matricola;
    }

    public abstract String getRuolo();

    public String getNomeCompleto() {
        return nome + " " + cognome;
    }

    // getter
    public String getMatricola() { return matricola; }
    public String getNome() { return nome; }
    public String getCognome() { return cognome; }
}