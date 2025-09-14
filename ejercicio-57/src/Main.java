import java.util.Random;

public class Main {
    public static void main(String[] args) {
        int[] temperaturas = new int[300];
        Random azar = new Random();
        float media = 0;
        int ocurrencia = 0;
        int maxima = Integer.MIN_VALUE;
        int minima = Integer.MAX_VALUE;

        for (int i = 0; i < 300; i++)
        {
            temperaturas[i] = azar.nextInt(66) - 20;
            media += temperaturas[i];
            if (temperaturas[i] >= 0 && temperaturas[i] <= 3)
                ocurrencia++;
            if (maxima < temperaturas[i])
                maxima = temperaturas[i];
            if (minima > temperaturas[i])
                minima = temperaturas[i];
            if (i == 259)
            {
                media /= 300;
                System.out.println("La temperatura media de 300 temperaturas es " + media);
                System.out.println("El número de veces que ha ocurrido una temperatura entre 0 y 3 grados es " + ocurrencia);
                System.out.println("La temperatura maxima es " + maxima);
                System.out.println("La temperatura minima es " + minima);
            }
        }
    }
}