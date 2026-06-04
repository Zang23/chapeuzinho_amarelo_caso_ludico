package src.main.java.model;
public class Lobo {
    private boolean perigoso;

    public Lobo(boolean perigoso) {
        this.perigoso = perigoso;
    }

    public boolean isPerigoso() { return perigoso; }
    public void setPerigoso(boolean perigoso) { this.perigoso = perigoso; }
}