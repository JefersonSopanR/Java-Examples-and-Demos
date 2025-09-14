package juego;

import java.io.File;
import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.util.*;

public class Wordle implements Juego{
	//Atributos
	private int turnoActual;
	private int turnoMaximo;
	private String palabraOculta;
	private List<String> intentos;

	//Constructor
	public Wordle() {
		this.palabraOculta = this.getPalabraAleatoria();
		this.intentos = new ArrayList<>();
		this.turnoActual = 0;
		this.turnoMaximo = 5;
	}

	//Métodos

	/**
	 * Método que devuelve una palabra aleatoria del ArrayList obtenido del método {@link #getPalabrasDiccionario()}
	 * @return Un String aleatorio de entre todas las palabras disponibles en diccionario.txt
	 */
	private String getPalabraAleatoria() {
		LocalDate actualdia = LocalDate.now();
		int semilla = actualdia.hashCode();
		List<String> palabras = this.getPalabrasDiccionario();
		Random random = new Random(semilla);
		int indice = random.nextInt(palabras.size());

		return palabras.get(indice);

	}

	/**
	 * Método que vuelca todas las palabras contenidas en diccionario.txt a un ArrayList de Strings, el cual
	 * es retornado.
	 * @return ArrayList<String> Lista con las palabras que había en diccionario.txt
	 */
	private List<String> getPalabrasDiccionario() {
		//Creamos el ArrayList vacío
		List<String> palabras = new ArrayList<String>();

		//Volcamos el diccionario.txt al arrayList
		File diccionario = new File("diccionario.txt");
		try {
			Scanner entrada = new Scanner(diccionario);
			//Si hay una línea siguiente en el archivo, seguimos
			while (entrada.hasNextLine()) {
				//Leemos la línea del diccionario
				String palabra = entrada.nextLine();
				//Y la añadimos al ArrayList
				String mayuscula = palabra.toUpperCase();
				if (!mayuscula.contains("Á") && !mayuscula.contains("É") && !mayuscula.contains("Í") &&
						!mayuscula.contains("Ó") && !mayuscula.contains("Ú")) {

					palabras.add(palabra.toUpperCase());
				}
			}
			entrada.close();
		} catch (FileNotFoundException e) {
			System.out.println(e.getMessage());
		}
		return palabras; 
	}

	//Método que indica si debemos seguir jugando o no
	public boolean seguirJugando() {
        return !this.haGanado() && (this.turnoActual <= this.turnoMaximo);
    }

	//Método que agrega una palabra como intento, a la lista de intentos
	private void agregarIntento(String palabra) {
		this.intentos.add(palabra);

	}

	/**
	 * Método que avanza al siguiente turno.
	 * @return int Turno actual después de avanzar al siguiente
	 */
	public int pasaTurno() {
		this.turnoActual++;
		return this.turnoActual;
	}

	/**
	 * Método que indica si el jugador ha ganado o no. Ha ganado cuando el ArrayList con los intentos
	 * contiene la palabra oculta
	 * @return true Si la palabra oculta está ya dentro del ArrayList de intentos, o false en caso contrario
	 */
	public boolean haGanado() {
		return this.intentos.contains(this.palabraOculta);
	}

	/**
	 * Método que agrega un intento en la lista de palabras intentadas.  
	 * 1. Lo pasamos por un filtro {@link #ajustaIntento(String)}, que ajusta la longitud de la palabra 
	 * a 5 caracteres.
	 * 2. Lo agrega a la lista de intentos.
	 * 3. Llama al método {@link #mostrarTodosIntentos()} para mostrar por pantalla todos los intentos anteriores
	 * con sus colores. 
	 * @param intento String con el intento que queremos probar
	 */
	public void pruebaPalabra(String intento) {
		this.agregarIntento(this.ajustaIntento(intento));
		this.mostrarTodosIntentos();
	}

	/**
	 * Método que ajusta la longitud del intento a 5 caracteres:
	 * Si intento tiene longitud superior a 5, devuelve los 5 primeros caracteres. 
	 * Si tiene menos, le añade tantos guiones como necesite para tener 5. 
	 * Si tiene 5 caracteres, lo devuelve igual.
	 * En todos los casos, lo devolvemos en mayúsculas.
	 * @param intento String con el intento 
	 * @return Devuelve la cadena ajustada a 5 caracteres, y en mayúsculas.
	 */
	private String ajustaIntento(String intento) {
		if (intento.length() > 5)
			return intento.substring(0,5).toUpperCase();
		else if (intento.length() < 5)
		{
			int tamaño = intento.length();
			StringBuilder completo = new StringBuilder(intento);
			while (tamaño < 5)
			{
				completo.append('-');
				tamaño++;
			}
			return completo.toString().toUpperCase();
		}
		else
			return intento.toUpperCase();
	}

	/**
	 * Método que muestra los intentos por pantalla de forma bonita y en colores
	 */
	private void mostrarTodosIntentos() {
		for (String intento : this.intentos) {
			String[] colores = this.obtenerArrayColor(intento);
			this.mostrarIntentoColores(intento, colores);
		}
	}

	/**
	 * Devolvemos un array que contiene los colores en los que se tiene que poner cada letra del intento especificado
	 * por parámetros. El array tendrá una lista de String con los colores en orden según las letras:
	 * 	<ul>
	 * 		<li>Verde si la letra del intento coincide con la posición de la letra de la palabra oculta.</li>
	 * 		<li>Amarilla si la letra del intento existe en la palabra oculta, pero en otra posición.</li>
	 * 		<li>Gris si la letra no existe en la palabra oculta.</li>
	 * 	</ul>
	 * @param intento Palabra que debemos examinar y comprobar sus posiciones.
	 * @return Un array que tiene tantos elementos como longitud tenga el intento, y que cada elemento es el color que le corresponde a la letra en la misma posición.
	 * 
	 */
	private String[] obtenerArrayColor(String intento) {
		//Crea un array de tantos elementos como longitud tenga el intento, y lo llena todo de NEGRO, inicialmente
		String[] colores = new String[intento.length()];
		Arrays.fill(colores, Colores.BLACK);

		//Recorremos la palabra intentada, letra a letra
		for (int i=0; i<= intento.length()-1; i++) {
			String letraIntento = intento.charAt(i) + "";
			//Si la letra está contenida en la palabra oculta, la ponemos en amarillo
			//y si además, coincide en posición, la ponemos en verde.
			if (this.palabraOculta.contains(letraIntento)) {
				colores[i] = Colores.YELLOW;
				if (intento.charAt(i) == this.palabraOculta.charAt(i)) {
					colores[i] = Colores.GREEN;
				}
			}
		}
		return colores;
	}

	/**
	 * Método que recibe el intento, y los colores que tiene que ponerle a cada letra, y lo imprime por pantalla
	 * @param intento String Palabra que ha intentado
	 * @param colores String[] de colores que contiene un array con los 5 colores que debe ponerle a cada letra
	 */
	private void mostrarIntentoColores(String intento, String[] colores) {
		StringBuilder palabraBonita = new StringBuilder(Colores.RESET);
		for (int i=0; i <= intento.length()-1; i++) {
			palabraBonita.append(colores[i]);
			palabraBonita.append(intento.charAt(i)).append(" ");
		}
		System.out.println(palabraBonita + Colores.RESET);
	}

	/**
	 * Método que devuelve la palabra oculta en CYAN. Al final se añade el color RESET para que lo siguiente
	 * se escriba con los colores por defecto.
	 * @return String La palabra oculta en color CYAN.
	 */
	public String desvelarPalabraOculta() {
        return Colores.CYAN + palabraOculta + Colores.RESET;
	}



	@Override
	public String toString() {
		return "Wordle{" +
				"turnoActual=" + turnoActual +
				", turnoMaximo=" + turnoMaximo +
				", palabraOculta='" + palabraOculta + '\'' +
				", intentos=" + intentos +
				'}';
	}
}
