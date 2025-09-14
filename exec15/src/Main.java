import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        final int constante = 1234;

        int i = 3;
        System.out.println("Por favor ingrese un pin de 4 cifras (Cuenta con 3 intentos)");
        while (i >= 1)
        {
            Scanner teclado = new Scanner(System.in);
            int pass = teclado.nextInt();
            if (pass == constante) {
                System.out.println("Bienvenido!");
                i = -1;
            }
            i--;
            if (i == 0) {
                System.out.println("Lo sentimos...! No hay mas intentos disponibles");
            }
            else if (i >= 0) {
                System.out.println("Pin incorrecto, intenta de nuevo (intento restantes " + i + ")");
            }
        }

    }
}