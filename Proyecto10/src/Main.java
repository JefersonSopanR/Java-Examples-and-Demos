import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        /*
            Introducir 3 números distintos por teclado.
            Mostrarlos ordenados de menor a mayor.
            No usar nada que no hayamos visto en clase.
         */
        System.out.println("Please enter 3 number");
        System.out.println("Number 1: ");
        Scanner keyboard = new Scanner(System.in);
        int num1 = keyboard.nextInt();
        System.out.println("Number 2: ");
        int num2 = keyboard.nextInt();
        System.out.println("Number 3: ");
        int num3 = keyboard.nextInt();

        if (num1 < num2 && num1 < num3 )
        {
            System.out.println(num1);
            if (num2 < num3)
            {
                System.out.println(num2);
                System.out.println(num3);
            }
            else
            {
                System.out.println(num3);
                System.out.println(num2);
            }
        }
        if (num2 < num1 && num2 < num3 )
        {
            System.out.println(num2);
            if (num1 < num3)
            {
                System.out.println(num1);
                System.out.println(num3);
            }
            else
            {
                System.out.println(num3);
                System.out.println(num1);
            }
        }
        if (num3 < num1 && num3 < num2 )
        {
            System.out.println(num3);
            if (num2 < num1)
            {
                System.out.println(num2);
                System.out.println(num1);
            }
            else
            {
                System.out.println(num1);
                System.out.println(num2);
            }
        }

    }
}