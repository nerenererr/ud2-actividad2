package usuarios;

import articulos.Articulo;
// Clase Cliente que hereda de Usuario
public class Cliente extends Usuario {
    private Articulo articulo; // Artículo actualmente alquilado por el cliente
    private int numSocio;

    public Cliente(String nombreUsuario, String contrasenya, int id, int anyoNacimiento, Articulo articulo, int numSocio) {
        super(nombreUsuario, contrasenya, id, anyoNacimiento);
        this.articulo = articulo;
        this.numSocio = numSocio;
    }

    public Cliente() {
    }

    public Articulo getArticulo() {
        return articulo;
    }

    public void setArticulo(Articulo articulo) {
        this.articulo = articulo;
    }

    public int getNumSocio() {
        return numSocio;
    }

    public void setNumSocio(int numSocio) {
        this.numSocio = numSocio;
    }

    public double calcularPrecio(int numArticulos, int dias) {
        return this.articulo.getPrecioPorDia() * numArticulos * dias;
    }// Calcula el precio del alquiler del artículo asignado

    @Override
    public String toString() {
        return "Cliente " + this.getNombreUsuario() + " (" + this.getId() +")";
    }
}
