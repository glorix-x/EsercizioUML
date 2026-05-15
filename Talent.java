package simulazioni_verifiche.verifica_15_12.talent;

import java.util.ArrayList;

public class Talent {
    private String nome;
    private ArrayList<Puntata> puntate = new ArrayList<>();
    private ArrayList<Concorrente> concorrentiTalent = new ArrayList<>();
    public Talent(String nome) {
        this.nome = nome;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public ArrayList<Puntata> getPuntate() {
        return puntate;
    }
    public void setPuntate(ArrayList<Puntata> puntate) {
        this.puntate = puntate;
    }
    public ArrayList<Concorrente> getConcorrentiTalent() {
        return concorrentiTalent;
    }
    public void setConcorrentiTalent(ArrayList<Concorrente> concorrentiTalent) {
        this.concorrentiTalent = concorrentiTalent;
    }
    //metodi
    public boolean addPuntata(Puntata p){
        for (Puntata puntata : puntate) {
            if(puntata.equals(p)) return false;
        }
        puntate.add(p);
        return true;
    }
    public boolean addConcorrente(Concorrente c){
        for (Concorrente concorrente : concorrentiTalent) {
            if(concorrente.equals(c)) return false;
        }
        concorrentiTalent.add(c);
        return true;
    }
    public Concorrente concorrenteEliminato(Puntata p){
        return p.getConcorrenteEliminato();
    }
    public Concorrente concorrentePiuPiatti(){
        Concorrente maxPiatti = concorrentiTalent.get(0);
        for (Concorrente concorrente : concorrentiTalent) {
            if(maxPiatti.getPiatti().size()>concorrente.getPiatti().size()) maxPiatti = concorrente;
        }
        return maxPiatti;
    }
    public String stampaPuntate(){
        String stampare = "";
        for (Puntata puntata : puntate) {
            stampare+= puntata.toString()+"\n";
        }
        return stampare;
    }
    public int piattiRangeVoti(int inizio, int fine){
        int counter = 0;
        for (Concorrente concorrente : concorrentiTalent) {
            for (Piatto piatto : concorrente.getPiatti()) {
                if(piatto.getVotoRicevuto()>=inizio && piatto.getVotoRicevuto()<=fine) counter++;
            }
        }
        return counter;
    }
}
