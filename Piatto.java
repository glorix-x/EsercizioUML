package simulazioni_verifiche.verifica_15_12.talent;

public class Piatto {
    private String nome;
    private String tipo;
    private int votoRicevuto;
    public Piatto(String nome, String tipo, int votoRicevuto) {
        this.nome = nome;
        this.tipo = tipo;
        this.votoRicevuto = votoRicevuto;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getTipo() {
        return tipo;
    }
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    public int getVotoRicevuto() {
        return votoRicevuto;
    }
    public void setVotoRicevuto(int votoRicevuto) {
        this.votoRicevuto = votoRicevuto;
    }
    
}
