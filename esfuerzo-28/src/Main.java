public class Main {
    public static void main(String[] args) {

        int num = 0;
        char chr = 'B';
        while (num < 100) {
            chr = 'B';
            while (chr <= 'Z' && chr >= 'B') {
                if (num == 0)
                    System.out.print("0000"+"-"+chr);
                else if (num < 10)
                   System.out.print("000" + num + "-" + chr);
                else if (num < 100)
                    System.out.print("00" + num + "-" + chr);
                else if (num < 1000)
                    System.out.print("0" + num + "-" + chr);
                else
                    System.out.print(num + "-" + chr);
                System.out.println();
                chr++;
            }
            num++;
        }
    }
}