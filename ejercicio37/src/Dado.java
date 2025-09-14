public class Dado {
    public int numero_de_caras;
    public int lanzado;
    public int acumulado;

    public void lanzar()
    {
        lanzado = (int)(Math.random() * numero_de_caras) + 1;
        acumulado += lanzado;
        System.out.print("tirada: " + lanzado + "  ");
        System.out.println("Acumulado: " + acumulado);
    }

}
