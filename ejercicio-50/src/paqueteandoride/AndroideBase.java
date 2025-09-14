package paqueteandoride;

public class AndroideBase {
    private String nombre;
    public String getNombre() {
        return nombre;
    }

    public AndroideBase setNombre(String nombre) {
        this.nombre = nombre;
        return this;
    }

    public String getNumeroSerie() {
        return String.valueOf(this.hashCode());
    }

    public String saludar(){
        return "Hola me llamo " + getNombre();
    }

    @Override
    public String toString() {
      return  getClass().getName() + " {" + "nombre='" + getNombre() + '\'' + ", numeroSerie='" + getNumeroSerie() + '\'' + '}';
    }
}
