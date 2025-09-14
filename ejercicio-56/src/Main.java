public class Main {
    public static void main(String[] args) {

        String[] str = {"Primavera", "Verano", "Otoño", "Invierno"};
        for (int i = 3; i >= 0; i--)
        {
            str[i] = str[i].toUpperCase();
            System.out.println(str[i]);
        }
    }
}