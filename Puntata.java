package simulazioni_verifiche.verifica_15_12.talent;

import java.time.LocalDate;

public class Puntata {
    private String codice;
    private LocalDate data;
    private int durata;
    private Concorrente concorrenteEliminato;
    public Puntata(String codice, LocalDate data, int durata, Concorrente concorrenteEliminato) {
        this.codice = codice;
        this.data = data;
        this.durata = durata;
        this.concorrenteEliminato = concorrenteEliminato;
    }
    public String getCodice() {
        return codice;
    }
    public void setCodice(String codice) {
        this.codice = codice;
    }
    public LocalDate getData() {
        return data;
    }
    public void setData(LocalDate data) {
        this.data = data;
    }
    public int getDurata() {
        return durata;
    }
    public void setDurata(int durata) {
        this.durata = durata;
    }
    public Concorrente getConcorrenteEliminato() {
        return concorrenteEliminato;
    }
    public void setConcorrenteEliminato(Concorrente concorrenteEliminato) {
        this.concorrenteEliminato = concorrenteEliminato;
    }
    
}
