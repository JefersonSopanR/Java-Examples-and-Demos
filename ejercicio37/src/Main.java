public class Main {
    public static void main(String[] args) {

        /*
        Vamos a crear una clase Dado. Tendrá como atributo el número de caras, y tendrá un método llamado lanzar()
        que mostrará por pantalla un número entre 1 y el número de caras.
        Crear una clase principal con un método main, donde instanciaremos un objeto de la clase Dado, se le asigna un número de caras,
         y lo lanzamos para comprobar que se hace bien.

         */
        Dado dado = new Dado();
        dado.numero_de_caras = 6;

        for (int i = 0; i <=10;i++)
        {
            dado.lanzar();
        }
    }
}