package articulos;
// Clase Libro que hereda de Articulo para utilizar sus atributos y métodos
public class Libro extends Articulo {
    // Atributos específicos de Libro
    private String autor;
    private int numPaginas;
    // Enum para definir un conjunto fijo de géneros literarios
    public enum Genero {MISTERIO, TERROR, ACCION, HISTORIA, FANTASIA}
    private Genero genero;

    public Libro(String titulo, int anyoLanzamiento, double precioPorDia, String autor, int numPaginas, Genero genero) {
        super(titulo, anyoLanzamiento, precioPorDia);
        // Llama al constructor de la clase padre
        this.autor = autor;
        this.numPaginas = numPaginas;
        this.genero = genero;
    }

    public Libro() {
    }

    // Constructor que asigna un valor por defecto de 100 páginas
    public Libro(String titulo, int anyoLanzamiento, double precioPorDia, String autor, Genero genero) {
        super(titulo, anyoLanzamiento, precioPorDia);
        this.autor = autor;
        this.genero = genero;
        this.numPaginas = 100;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getNumPaginas() {
        return numPaginas;
    }

    public void setNumPaginas(int numPaginas) {
        this.numPaginas = numPaginas;
    }

    public Genero getGenero() {
        return genero;
    }

    public void setGenero(Genero genero) {
        this.genero = genero;
    }

    public boolean esLargo() {
        return this.numPaginas > 200;
    }

    @Override
    public String toString() {
        return "[Libro] " + this.getTitulo() + ", de " + this.autor + " (" + this.getPrecioPorDia() + " €/día)";
    }
}
