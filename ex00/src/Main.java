import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        System.out.print("Introduzca una letra: ");
        Scanner teclado = new Scanner(System.in);
        String letter = teclado.nextLine();

        if (letter.length() == 1)
        {
            if (letter.equals("a") || letter.equals("e") || letter.equals("i") || letter.equals("o") || letter.equals("u")) {
                System.out.println("es vocal");
            }
            else if (letter.equals("A") || letter.equals("E") || letter.equals("I") || letter.equals("O") || letter.equals("U")) {
                System.out.println("es vocal");
            }
            else {
                System.out.println("es not vocal");
            }
        }
        else
        {
            System.out.println("is not vocal");
        }
    }
}