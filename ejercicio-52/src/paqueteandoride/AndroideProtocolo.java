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

    public String traducir(String string)
    {
        int i = 0;
        char[] str = string.toCharArray();
        String caracteres = "abcdefghijklmnopqrstuvwxyzabcdefghijklm";
        while (i < string.length())
        {
            if (str[i] >= 'a' && str[i] <= 'z')
                str[i] = string.charAt(i);
            else if (str[i] >= 'A' && str[i] <= 'Z')
                str[i] = string.toUpperCase().charAt(i);
            else
                str[i] = string.charAt(i);
            i++;
        }
        return str.toString();
    }
}
