package figuras;

public class Triangulo extends FiguraGeometrica {
    private double base;
    private double altura;

    public Triangulo(String nombre, String color, double base, double altura)
    {
        this.altura = altura;
        this.base = base;
        setNombre(nombre);
        setColor(color);
        setArea(area());
    }

    public double getBase() {
        return base;
    }

    public Triangulo setBase(double base) {
        this.base = base;
        return this;
    }

    public double getAltura() {
        return altura;
    }

    public Triangulo setAltura(double altura) {
        this.altura = altura;
        return this;
    }

    public double area()
    {
        double area = (base * altura) / 2;
        setArea(area);
        return area;
    }
}
