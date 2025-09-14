public class Pelicula implements Comparable<Pelicula> {
    private String nombre;
    private int year;

    public Pelicula(String nombre, int year) {
        this.nombre = nombre;
        this.year = year;
    }

    public String getNombre() {
        return nombre;
    }

    public Pelicula setNombre(String nombre) {
        this.nombre = nombre;
        return this;
    }

    public Pelicula setYear(int year) {
        this.year = year;
        return this;
    }

    public int getYear() {
        return year;
    }

    @Override
    public int compareTo(Pelicula otra) {
        // Ordena por año, y si son iguales, por nombre
        int comparacionYear = Integer.compare(this.year, otra.year);
        return (comparacionYear != 0) ? comparacionYear : this.nombre.compareTo(otra.nombre);
    }

    @Override
    public String toString() {
        return nombre + " (" + year + ")";
    }
}

