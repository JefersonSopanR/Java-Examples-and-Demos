import java.util.Random;

public class Planeta {
    private double distancia;
    private char elemento;
    private float gravedad;
    private boolean hayAtmosfera;

    //region Constructores
    //Constructor por defecto (que genera los valores de los atributos al azar)
    public Planeta() {
        Random random = new Random();
        this.distancia = random.nextInt(2, 1501);
        this.elemento = random.nextBoolean() ? 'C' : 'S';
        this.gravedad = random.nextFloat(2,21);
        this.hayAtmosfera = random.nextBoolean();
    }

    //Constructor que recibe todos los parámetros
    public Planeta(double distancia, char elemento, float gravedad, boolean hayAtmosfera) {
        this.distancia = distancia;
        this.elemento = elemento;
        this.gravedad = gravedad;
        this.hayAtmosfera = hayAtmosfera;
    }
    //endregion

    //region Getters y setters
    public float getGravedad() {
        return gravedad;
    }

    public void setGravedad(float gravedad) {
        this.gravedad = gravedad;
    }

    public char getElemento() {
        return elemento;
    }

    public void setElemento(char elemento) {
        this.elemento = elemento;
    }

    public double getDistancia() {
        return distancia;
    }

    public void setDistancia(double distancia) {
        this.distancia = distancia;
    }

    public boolean isHayAtmosfera() {
        return hayAtmosfera;
    }

    public void setHayAtmosfera(boolean hayAtmosfera) {
        this.hayAtmosfera = hayAtmosfera;
    }
    //endregion

    public boolean hayVida() {
        return this.distancia >= 100 && this.distancia <= 300 &&
                this.hayAtmosfera &&
                this.elemento == 'C' &&
                this.gravedad >= 5 && this.gravedad <= 15;
    }

    @Override
    public String toString() {
        return "Planeta{" +
                "distancia=" + distancia +
                ", elemento=" + elemento +
                ", gravedad=" + gravedad +
                ", hayAtmosfera=" + hayAtmosfera +
                ", hayVida()=" + this.hayVida() +
                '}';
    }
}