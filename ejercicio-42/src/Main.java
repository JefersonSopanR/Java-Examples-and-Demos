public class Main {
    public static void main(String[] args) {

        Planeta tierra = new Planeta(150, 'C', 9.8, true);
        Planeta randon = new Planeta();

        System.out.println(tierra.toString() + ". ¿Es habitable? " + tierra.hayVida());
        System.out.println(randon.toString() + ". ¿Es habitable? " + randon.hayVida());
    }
}