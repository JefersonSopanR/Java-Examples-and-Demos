import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num1 = teclado.nextInt();
        int num = num1 - 1;
        while (num1 + 1> num ) {
            System.out.print("Enter a greater number: ");
            int num2 = teclado.nextInt();
            num = num2;
        }
    }
}