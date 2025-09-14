package figuras;

public class FiguraGeometrica {
    private String color;
    private String nombre;
    private double area;

    public FiguraGeometrica()
    {
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getArea() {
        return area;
    }

    public void setArea(double area) {
        this.area = area;
    }

    @Override
    public String toString() {
        return getClass().getName() + " {" +
                "nombre='" + getNombre() + '\'' +
                ", area='" + getArea() + '\'' +
                ", color='" + getColor() + '\'' + '}';
    }
}
