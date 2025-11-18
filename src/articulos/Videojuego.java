package articulos;
// Clase Videojuego que hereda de Articulo
public class Videojuego extends Articulo {
    private String director;
    private  String plataformas;
    private int pegi;

    public Videojuego(String titulo, int anyoLanzamiento, double precioPorDia, String director, String plataformas, int pegi) {
        super(titulo, anyoLanzamiento, precioPorDia);
        this.director = director;
        this.plataformas = plataformas;
        this.pegi = pegi;
    }

    public Videojuego() {
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public String getPlataformas() {
        return plataformas;
    }

    public void setPlataformas(String plataformas) {
        this.plataformas = plataformas;
    }

    public int getPegi() {
        return pegi;
    }

    public void setPegi(int pegi) {
        this.pegi = pegi;
    }

    public boolean paraAdultos() {
        return this.pegi >= 18;
    } // Comprueba si el videojuego es para mayores de 18 años

    public boolean esApto(int edad) {
        return this.pegi <= edad;
    } // Comprueba si el videojuego es apto para una edad determinada

    @Override
    public String toString() {
        return "[Videojuego] " + this.getTitulo() + ", de " + this.director + " (" + this.getPrecioPorDia() + " €/día)";
    }
}
