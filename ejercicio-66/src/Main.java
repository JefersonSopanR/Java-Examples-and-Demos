import java.util.Scanner;
import java.util.TreeSet;

import java.util.Scanner;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);  // Agrega System.in aquí
        int opcion;
        TreeSet<Pelicula> pelis = new TreeSet<>();

        do {
            System.out.println("Seleccione una opción: \n1. Agregar película\n2. Mostrar películas\n3. Salir");
            opcion = input.nextInt();
            input.nextLine(); // Consumir el salto de línea

            if (opcion == 1) {
                System.out.println("Ingrese el nombre de la película:");
                String nombre = input.nextLine();
                System.out.println("Ingrese el año de la película:");
                int year = input.nextInt();
                input.nextLine(); // Consumir el salto de línea
                pelis.add(new Pelicula(nombre, year));
            } else if (opcion == 2) {
                System.out.println("Películas:");
                System.out.println(pelis);
            }
        } while (opcion != 3);

        input.close(); // Cerrar el Scanner al final
    }
}
