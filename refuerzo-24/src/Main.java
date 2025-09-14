import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        System.out.println("Introduza una palabra");
        Scanner teclado = new Scanner(System.in);
        String str1 = teclado.nextLine();
        String str2 = str1.toLowerCase();
        int j = 0;
        int len1 = str2.length();
        String str = "";
        while (j < len1) {
            if (str2.charAt(j) >= 97 && str2.charAt(j) <= 122) {
                str += str2.charAt(j);
            }
            j++;
        }
        int i = 0;
        int len = str.length() - 1;
        boolean is = false;
        while (i <= len && !is) {
            if (str.charAt(i) == str.charAt(len))
            {
                i++;
                len--;
                if (i >= len)
                {
                    is = true;
                }
            }
            else
                len = 0;
        }
        if (is)
            System.out.println("is");
        else
            System.out.println("no");

    }
}