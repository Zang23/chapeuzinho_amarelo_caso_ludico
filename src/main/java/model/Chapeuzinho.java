package src.main.java.model;
public class Chapeuzinho {
    private String nome;
    private boolean possuiDoces;
    private boolean viva;

    public Chapeuzinho(String nome) {
        this.nome = nome;
        this.possuiDoces = true;
        this.viva = true;
    }

    public String getNome()          { return nome; }
    public boolean isPossuiDoces()   { return possuiDoces; }
    public boolean isViva()          { return viva; }

    public void setPossuiDoces(boolean possuiDoces) { this.possuiDoces = possuiDoces; }
    public void setViva(boolean viva)               { this.viva = viva; }
}