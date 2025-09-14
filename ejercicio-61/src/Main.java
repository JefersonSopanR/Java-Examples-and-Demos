import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<Planeta> planetas = new ArrayList<>();

        float hayvida = 0;
        for (int i = 0; i < 5000; i++)
        {
            planetas.add(new Planeta());
            if (planetas.getLast().hayVida())
                hayvida++;
            if (i == 4999)
            {
                System.out.println(hayvida);
                System.out.println((hayvida / 4999) * 100);
            }
        }

    }
}