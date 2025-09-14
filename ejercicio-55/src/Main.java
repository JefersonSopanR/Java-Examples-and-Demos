import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        System.out.println("Introduzca 10 temperaturas");
        Scanner input = new Scanner(System.in);
        int[] temperaturas = new int[10];
        for (int i = 0; i < 10; i++)
        {
            System.out.println("Temperatura " + (i + 1) + ": ");
            temperaturas[i] = input.nextInt();
        }
        for (int i = 0; i < 10; i++)
        {
            System.out.println("Temperatura " + (i + 1)  + " es " + temperaturas[i]);
        }
        int max;
        max = temperaturas[0];
        for (int j = 0; j < 10; j++)
        {
            if (max < temperaturas[j])
                max = temperaturas[j];
        }
        System.out.println("La maxima temperatura es :" + max);
    }
}