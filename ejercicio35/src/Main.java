public class Main {
    public static void main(String[] args) {

        Telefono phone = new Telefono();

        phone.modelo = "new phone";
        phone.fabricante = "telefonica";
        phone.año = 2024;
        phone.seguridad_biometrica = true;

        Telefono phone1 = new Telefono();

        phone1.modelo = "old phone";
        phone1.fabricante = "telefonica";
        phone1.año = 2000;
        phone1.seguridad_biometrica = false;

        Telefono phone2 = new Telefono();

        phone2.modelo = "normal phone";
        phone2.fabricante = "apple";
        phone2.año = 2015;
        phone2.seguridad_biometrica = false;

        phone.print();
        System.out.println();
        phone1.print();
        System.out.println();
        phone2.print();
    }
}