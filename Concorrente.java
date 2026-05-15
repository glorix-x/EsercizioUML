package simulazioni_verifiche.verifica_15_12.talent;

import java.util.ArrayList;

public class Concorrente {
    private String nome;
    private String cognome;
    private int annoNascita;
    private String specializzazione;
    ArrayList<Piatto> piatti= new ArrayList<>();
    public Concorrente(String nome, String cognome, int annoNascita, String specializzazione) {
        this.nome = nome;
        this.cognome = cognome;
        this.annoNascita = annoNascita;
        this.specializzazione = specializzazione;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getCognome() {
        return cognome;
    }
    public void setCognome(String cognome) {
        this.cognome = cognome;
    }
    public int getAnnoNascita() {
        return annoNascita;
    }
    public void setAnnoNascita(int annoNascita) {
        this.annoNascita = annoNascita;
    }
    public String getSpecializzazione() {
        return specializzazione;
    }
    public void setSpecializzazione(String specializzazione) {
        this.specializzazione = specializzazione;
    }
    public ArrayList<Piatto> getPiatti() {
        return piatti;
    }
    public void setPiatti(ArrayList<Piatto> piatti) {
        this.piatti = piatti;
    }
    
}
