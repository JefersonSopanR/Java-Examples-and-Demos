package paqueteandoride;

import java.util.Random;

public class AndroideEstelar extends AndroideBase {

    public boolean volar()
    {
        Random volar = new Random();
        return volar.nextBoolean();
    }

    public boolean hackear(String codigo)
    {
        Random llave = new Random();
        int i = llave.nextInt(100);
        return i < 85;
    }
}
