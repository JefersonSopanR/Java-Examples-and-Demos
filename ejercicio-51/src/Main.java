import figuras.Circulo;
import figuras.FiguraGeometrica;
import figuras.Triangulo;
import figuras.Cuadrado;
import figuras.Rectangulo;

public class Main {
    public static void main(String[] args) {

        Circulo circulo = new Circulo("circulo", "rojo", 4);
        Cuadrado cuadrado = new Cuadrado("cuadrado", "azul", 12);
        Triangulo triangulo = new Triangulo("triangulo", "amarillo", 4, 6);
        Rectangulo rectangulo = new Rectangulo("rectangulo", "verde", 4, 6);

        System.out.println(circulo.toString());
        System.out.println(cuadrado.toString());
        System.out.println(triangulo.toString());
        System.out.println(rectangulo.toString());

    }
}