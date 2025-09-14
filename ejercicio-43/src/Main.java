public class Main {
    public static void main(String[] args) {

        Cuenta cuenta1 = new Cuenta("ES7610070024 0390032100", 0);
        cuenta1.MostrarInfo();
        cuenta1.RetirarFondos(100);
        cuenta1.IngresarFondos(1000);
        cuenta1.MostrarInfo();
        cuenta1.RetirarFondos(500);
        cuenta1.IngresarFondos(1001);
        cuenta1.MostrarInfo();
    }
}