public class Main {
    public static void main(String[] args) {

        int min;
        for (int hora = 0; hora < 24; hora++)
        {
            min = 0;
            for (int minutos = min; minutos < 60; minutos++)
            {
                if (hora < 10)
                    System.out.print("0"+hora + ":");
                else
                    System.out.print(hora + ":");
                if (minutos < 10)
                    System.out.print("0"+minutos);
                else
                    System.out.print(minutos);
                System.out.println();
            }
        }
    }
}