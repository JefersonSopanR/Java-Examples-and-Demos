package figuras;

public class Rectangulo extends FiguraGeometrica{

    private double base;
    private  double altura;

    public double getAltura() {
        return altura;
    }

    public Rectangulo setAltura(double altura) {
        this.altura = altura;
        return this;
    }

    public double getBase() {
        return base;
    }

    public Rectangulo setBase(double base) {
        this.base = base;
        return this;
    }

    public Rectangulo(String nombre, String color, double base, double altura)
    {
        this.altura = altura;
        this.base = base;
        setColor(color);
        setNombre(nombre);
        setArea(area());
    }

    public double area()
    {
        double area = base * altura;
        setArea(area);
        return area;
    }
}
