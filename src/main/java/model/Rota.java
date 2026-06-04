package src.main.java.model;
public class Rota {
    private String tipo;
    private boolean possuiLobo;
    private Lobo lobo;

    public Rota(String tipo, boolean possuiLobo) {
        this.tipo = tipo;
        this.possuiLobo = possuiLobo;
        this.lobo = possuiLobo ? new Lobo(true) : null;
    }

    public String getTipo()        { return tipo; }
    public boolean isPossuiLobo()  { return possuiLobo; }
    public Lobo getLobo()          { return lobo; }

    public void setTipo(String tipo)               { this.tipo = tipo; }
    public void setPossuiLobo(boolean possuiLobo)  { this.possuiLobo = possuiLobo; }
    public void setLobo(Lobo lobo)                 { this.lobo = lobo; }
}