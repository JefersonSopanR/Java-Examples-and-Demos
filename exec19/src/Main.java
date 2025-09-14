import java.sql.SQLOutput;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        String black = "\033[30m";
        String red = "\033[31m";
        String green = "\033[32m";
        String yellow = "\033[33m";
        String blue = "\033[34m";
        String purple = "\033[35m";
        String cyan = "\033[36m";
        String white = "\033[37m";
        String reset = "\u001B[0m";
        boolean is_black = false;
        boolean is_red = false;
        boolean is_green = false;
        boolean is_yellow = false;
        boolean is_blue = false;
        boolean is_purple = false;
        boolean is_cyan = false;
        boolean is_white = false;
        Scanner teclado = new Scanner(System.in);
        String str = teclado.nextLine();
        int i = str.length() - 1;
        while (i >= 0)
        {
            if (!is_black){
                System.out.println(black + str.charAt(i) + reset);
                System.out.println(str.charAt(i));
                is_black = true;
            } else if (!is_red) {
                System.out.println(red + str.charAt(i) + reset);
                is_red = true;
            } else if (!is_green) {
                System.out.println(green + str.charAt(i) + reset);
                is_green = true;
            } else if (!is_yellow) {
                System.out.println(yellow + str.charAt(i) + reset);
                is_yellow = true;
            } else if (!is_blue) {
                System.out.println(blue + str.charAt(i) + reset);
                is_blue = true;
            } else if (!is_purple) {
                System.out.println(purple + str.charAt(i) + reset);
                is_purple = true;
            } else if (!is_cyan) {
                System.out.println(cyan + str.charAt(i) + reset);
                is_cyan = true;
            } else if (!is_white) {
                System.out.println(white + str.charAt(i) + reset);
                is_white = true;
            }
            else
            {
                is_black = false;
                is_red = false;
                is_green = false;
                is_yellow = false;
                is_blue = false;
                is_purple = false;
                is_cyan = false;
                is_white = false;
                i++;
            }
            i--;
        }
    }
}