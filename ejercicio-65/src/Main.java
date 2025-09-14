import java.util.Scanner;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {

        TreeSet<Integer> temperaturas = new TreeSet<>();
        Scanner input = new Scanner(System.in);
        System.out.println("Introduce 10 temperaturas");
        for (int i = 0; i < 10; i++)
        {
            System.out.println("Temperatura: " + (i + 1) );
            int j = input.nextInt();
            temperaturas.add(j);
        }
        int media = 0;
        for (int x: temperaturas)
        {
            media += x;
            System.out.println(x);
        }
        System.out.println(media / temperaturas.size());
    }
}