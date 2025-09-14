import paqueteandoride.AndroideBase;
import paqueteandoride.AndroideEstelar;
import paqueteandoride.AndroideProtocolo;

public class Main {
    public static void main(String[] args) {

        AndroideBase base = new AndroideBase();
        AndroideEstelar estelar = new AndroideEstelar();
        AndroideProtocolo protocolo = new AndroideProtocolo();
        System.out.println(protocolo.traducir("En su estómago encontrarás una nueva definición de dolor y sufrimiento mientras eres lentamente digerido por... mil años."));


    }
}