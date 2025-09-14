import java.util.Scanner;

import juego.Wordle;

public class Main {
    public static void main(String[] args) throws Exception {
    	
    	Scanner teclado = new Scanner(System.in);
        Wordle wordle = new Wordle();
        
        System.out.println("¡EMPEZAMOS A JUGAR! Tienes 6 intentos para adivinar la palabra");
        
        do {
        	System.out.println(wordle); //Esta línea la deberíamos comentar una vez esté terminado el ejercicio. Pero ahora nos viene bien porque vemos la palabra, los intentos, los turnos, etc.
        	System.out.print("\nPrueba una palabra: ");
            String intento = teclado.nextLine();
            wordle.pruebaPalabra(intento);
        	wordle.pasaTurno();
        } while (wordle.seguirJugando());

        System.out.println("Juego terminado");
        
        if (wordle.haGanado()) {
        	System.out.println("¡¡¡Acertaste la palabra!!!");
        } else {
        	System.out.println("No pudiste acertar la palabra.");
        	System.out.println("La palabra era : " + wordle.desvelarPalabraOculta());
        }
        
        System.out.println("Resumen del juego");
        System.out.println("-----------------");
        System.out.println(wordle);

        //Cerramos el teclado
        teclado.close();
        
    }
}
