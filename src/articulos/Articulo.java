package articulos; // Indica que se encuentra en una carpeta/paquete

public class Articulo {
    private String titulo;
    private int anyoLanzamiento;
    private double precioPorDia;
    // Atributos privados para proteger los datos y controlar el acceso

    // Constructor completo que inicializa todos los atributos
    public Articulo(String titulo, int anyoLanzamiento, double precioPorDia) {
        this.titulo = titulo;
        this.anyoLanzamiento = anyoLanzamiento;
        this.precioPorDia = precioPorDia;
    }
    // Constructor vacío para crear objetos sin valores iniciales
    public Articulo() {
    }

    // Getters y setters acceder y modificar los atributos
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getAnyoLanzamiento() {
        return anyoLanzamiento;
    }

    public void setAnyoLanzamiento(int anyoLanzamiento) {
        this.anyoLanzamiento = anyoLanzamiento;
    }

    public double getPrecioPorDia() {
        return precioPorDia;
    }

    public void setPrecioPorDia(double precioPorDia) {
        this.precioPorDia = precioPorDia;
    }

    public double calcularPrecio(int numArticulos, int dias) {
        return this.precioPorDia * numArticulos * dias;
    }

    @Override
    public String toString() {
        return "[Artículo] "+ this.titulo + " (" + this.precioPorDia + " €/día)";
    }
}
