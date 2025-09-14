package figuras;

public class Cuadrado extends FiguraGeometrica {

    public Cuadrado(String nombre, String color, double lado)
    {
        setColor(color);
        setNombre(nombre);
        this.lado = lado;
        setArea(area());
    }
    private double lado;

    public double getLado() {
        return lado;
    }

    public double area()
    {
        double area = lado * lado;
        setArea(area);
        return  area;
    }

    public Cuadrado setLado(double lado) {
        this.lado = lado;
        return this;
    }

}
