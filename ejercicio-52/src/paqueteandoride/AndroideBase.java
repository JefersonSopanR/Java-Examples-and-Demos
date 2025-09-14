package paqueteandoride;

public class AndroideBase {
    private String nombre;
    private Firmware firmware;

    public AndroideBase()
    {
        nombre = "(sin nombre)";
        new Firmware(1.0f);
    }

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
        return "Hola, soy un Androide y mi nombre es " + "[" + nombre + "]" ;
    }

    public boolean actualizar(Firmware nuevo_firmware)
    {
        if (nuevo_firmware.getVersion() > firmware.getVersion())
        {
            firmware = nuevo_firmware;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
      return  getClass().getName() + " {" + "nombre='" + getNombre() + '\'' + ", numeroSerie='" + getNumeroSerie() + '\'' + '}';
    }
}
