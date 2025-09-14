import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        int dni = teclado.nextInt();
        String data = "TRWAGMYFPDXBNJZSQVHLCKET";
        int resto = dni%23;
        System.out.println("su NIF es: " + dni + data.charAt(resto));
    }
}