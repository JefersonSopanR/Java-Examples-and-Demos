public class Main {

	public static void main(String[] args) {

		Censurador censurador = new Censurador();

		System.out.println(censurador); // No debe salir el hashcode
		
		System.out.println(censurador.censurar("Hola mequetrefe de pacotilla"));
		
	}

}
