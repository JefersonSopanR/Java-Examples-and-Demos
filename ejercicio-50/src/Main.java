import paqueteandoride.AndroideAsesino;
import paqueteandoride.AndroideBase;
import paqueteandoride.AndroideEstelar;
import paqueteandoride.AndroideProtocolo;

public class Main {
    public static void main(String[] args) {

        AndroideBase base = new AndroideBase();
        base.setNombre("base");
        AndroideEstelar estelar = new AndroideEstelar();
        estelar.setNombre("Estelar");
        AndroideAsesino asesino = new AndroideAsesino();
        asesino.setNombre("asesino");
        AndroideProtocolo protocolo = new AndroideProtocolo();
        protocolo.setNombre("protocolo");

        System.out.println(base.toString());
        System.out.println(estelar.toString());
        System.out.println(asesino.toString());
        System.out.println(protocolo.toString());
    }
}