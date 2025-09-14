import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        System.out.println("Ingrese su nombre: ");
        Scanner teclado = new Scanner(System.in);
        String name = teclado.nextLine();
        System.out.println("Ingrese su apellido: ");
        String apellido = teclado.nextLine();
        System.out.println("Ingrese su email: ");
        String email = teclado.nextLine();

        System.out.println("nombre y apellidos: " + name + " " + apellido + ", email: " + email);

    }
}