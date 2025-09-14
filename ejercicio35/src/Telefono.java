public class Telefono {
    public String fabricante;
    public String modelo;
    public int año;
    public boolean seguridad_biometrica;

    public void print() {
        System.out.println("Modelo: "+modelo+"\nFabricante: "+fabricante+"\nAño: "+ año +"\nseguridad biometrica: "+seguridad_biometrica);
    }
}
