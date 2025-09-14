import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        System.out.print("please enter a nmumber: ");
        Scanner teclado = new Scanner(System.in);
        int num = teclado.nextInt();
        if (num >= 50 && num <= 100)
            System.out.println("The number is in the range of 50-100");
        else
            System.out.println("The number is not in range of 50-100");
    }
}