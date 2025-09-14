package paqueteandoride;

public class AndroideProtocolo extends AndroideBase {
    private int formascomunicacion;

    public int getFormascomunicacion() {
        return formascomunicacion;
    }

    public AndroideProtocolo setFormascomunicacion(int formascomunicacion) {
        this.formascomunicacion = formascomunicacion;
        return this;
    }

    public String traducir(String str)
    {
        return str;
    }
}
