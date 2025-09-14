import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Ingrese 6 sueldos: ");
        int i = 1;
        int result = 0;
        while (i <= 6)
        {
            System.out.print("Sueldo " + i + ": ");
            int num = teclado.nextInt();
            result += num;
            i++;
        }
        System.out.println("El promdeio de los sueldo es: " + (result / 6f));
    }
}