import java.util.ArrayList;
import java.util.List;

import utilidades.Color;

import static jdk.internal.org.jline.utils.AttributedStyle.RED;

public class Censurador {
	
	private List<String> contenido;
	
	public Censurador() {
		this.contenido = inicializarCensura();
	}
	
	
	/**
	 * Método que nos devuelve un arrayList lleno con las palabras que 
	 * queremos censurar
	 * @return ArrayList<String> con las palabras rellenas
	 */
	private List<String> inicializarCensura() {
		//TODO debe crear un NUEVO arrayList y rellenarlo de las palabras que queremos censurar
		List<String> nuevalista = new ArrayList<>();
		nuevalista.add("mequetrefe");
		nuevalista.add("pacotilla");
		return nuevalista;
	}

	/**
	 * Método que recibe una palabra y la agrega al atributo contenido
	 * @param nuevaPalabra String con la palabra que queremos añadir al contenido de palabras censurables
	 * @return Un booleano si se añadió correctamente a la lista o false en caso contrario
	 */
	public boolean agregar(String nuevaPalabra) {
		//TODO hacer lo que dice la documentación
		return this.contenido.add(nuevaPalabra);
	}

	/**
	 * Método que recibe una palabra y la borra del contenido
	 * @param palabraBorrar String con la palabra que queremos borrar de contenido de palabras censurables
	 * @return Un booleano si se eliminó correctamente a la lista o false en caso contrario
	 */
	public boolean borrar(String palabraBorrar) {
		//TODO hacer lo que dice la documentación
		this.contenido.remove(palabraBorrar);
		return this.contenido.remove(palabraBorrar);
	}

	/**
	 * Método que recibe una cadena y retorna la misma cadena, sustituyendo las palabras censurables por asteriscos.
	 * Se comprueba la frase palabra por palabra, y si la palabra está incluida en la lista de palabras censurables,
	 * se sustituye por una versión censurada de la misma (empieza por la primera letra, le siguen asteriscos y termina
	 * por la última letra).
	 * @param cadena
	 * @return
	 */
	public String censurar(String cadena) {
		String[] cadenaPartida = cadena.split(" ");
		for (int i=0; i<=cadenaPartida.length -1; i++) {
			if (this.contenido.contains(cadenaPartida[i].toLowerCase())) {
				if (cadenaPartida[i].length() <3) {
					cadenaPartida[i] = "**";
				} else {
					cadenaPartida[i] = Color.RED +
							cadenaPartida[i].charAt(0) +
							"*".repeat(cadenaPartida[i].length() - 2) +
							cadenaPartida[i].charAt(cadenaPartida[i].length() - 1) +
							Color.RESET;
				}
			}
		}
		
		return String.join(" ", cadenaPartida);
	}
	
	
	//TODO Sobrescribir el método toString()


	@Override
	public String toString() {
		return "Censurador";
	}
}
