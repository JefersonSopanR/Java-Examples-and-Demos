import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.print("please enter a number: ");
        Scanner num = new Scanner(System.in);
        int number = num.nextInt();

        if (number < 0)
            System.out.println("the number is negative");
        if (number > 0)
            System.out.println("the number is positive");
        if (number == 0)
            System.out.println("the number is zero");
    }
}
