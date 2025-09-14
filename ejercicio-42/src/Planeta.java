import java.util.Random;

public class Planeta {
    private double distancia;
    private char elementos;
    private double gravedad;
    private boolean atmosfera;

    public boolean hayVida()
    {
        return this.atmosfera && this.elementos == 'C' && (this.gravedad >= 5.0 && this.gravedad <= 14.9) && (this.distancia >= 100 && this.distancia <= 300);
    }

    public String toString()
    {
        return "Planeta (" + "distancia = " + distancia + ", elementos = " + elementos + ", gravedad = " + gravedad + ", atmosfera = " + atmosfera + ")";
    }

    public Planeta(double distancia, char elementos, double gravedad, boolean atmosfera)
    {
        this.distancia = distancia;
        this.elementos = elementos;
        this.gravedad = gravedad;
        this.atmosfera = atmosfera;
    }

    public Planeta()
    {
        Random randon = new Random();
        this.distancia = randon.nextDouble() * (1500 - 2) + 2;
        String caracteres = "CS";
        this.elementos = caracteres.charAt(randon.nextInt(caracteres.length()));
        this.gravedad = randon.nextDouble() * 19 + 2.0;
        this.atmosfera = randon.nextBoolean();
    }

    public char getElementos() {
        return elementos;
    }

    public Planeta setElementos(char elementos) {
        this.elementos = elementos;
        return this;
    }

    public boolean isAtmosfera() {
        return atmosfera;
    }

    public Planeta setAtmosfera(boolean atmosfera) {
        this.atmosfera = atmosfera;
        return this;
    }

    public double getGravedad() {
        return gravedad;
    }

    public Planeta setGravedad(double gravedad) {
        this.gravedad = gravedad;
        return this;
    }

    public double getDistancia() {
        return distancia;
    }

    public Planeta setDistancia(double distancia) {
        this.distancia = distancia;
        return this;
    }
}
