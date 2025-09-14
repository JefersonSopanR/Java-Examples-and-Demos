import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.print("Ingrese su peso en Kg: ");
        Scanner teclado = new Scanner(System.in);
        float peso = teclado.nextFloat();
        if (peso < 0)
            peso *= -1;
        System.out.print("Ingrese su altura en metros: ");
        float altura = teclado.nextFloat();
        if (altura < 0)
            altura *= -1;

        float imc =  peso / (float)(Math.pow(altura, 2));

        System.out.println("tu imc es de: " + imc);

        if (imc <= 16.99)
            System.out.println("Tiene infra peso");
        else if (imc >= 17.00 && imc <= 24.99)
            System.out.println("Tiene peso normal");
        else if (imc >= 25)
            System.out.println("Tiene sobrepeso");
    }
}