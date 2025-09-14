import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        /*
            Introducir un número,
            y decir si se encuentra entre -100 y -50 ó entre 50 y 100 (todos inclusive),
             o si en ninguno de ellos.
         */
        System.out.println("Please enter a number: ");
        Scanner keyboard = new Scanner(System.in);
        int num = keyboard.nextInt();
        if (num >= -100 && num <= -50)
            System.out.println("The number is in the range of (-100 & -50)");
        else if (num >= 50 && num <= 100)
            System.out.println("The number is in the range of (50 & 100)");
        else
            System.out.println("The number is not in the range of (-100 & -50) and (50 & 100)");
    }
}