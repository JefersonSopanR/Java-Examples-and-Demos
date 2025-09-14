package figuras;

public class Circulo extends FiguraGeometrica{
    private double radio;
    private final double pi = 3.1415;

    public double getRadio() {
        return radio;
    }

    public Circulo setRadio(double radio) {
        this.radio = radio;
        return this;
    }

    public Circulo(String nombre, String color, double radio)
    {
        setNombre(nombre);
        setColor(color);
        this.radio =  radio;
        setArea(area());
    }
    public double area()
    {
        double area = pi * radio * radio;
        setArea(area);
        return area;
    }
}
