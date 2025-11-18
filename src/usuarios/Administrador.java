package usuarios;

import articulos.Articulo;
// Clase Administrador que hereda de Usuario
public class Administrador extends Usuario {
    // Enum para definir los roles posibles de un administrador
    public enum Rol {JEFE, VENDEDOR}
    private Rol rol;

    public Administrador(String nombreUsuario, String contrasenya, int id, int anyoNacimiento, Rol rol) {
        super(nombreUsuario, contrasenya, id, anyoNacimiento);
        this.rol = rol;
    }

    public Administrador() {
    }

    public Rol getRol() {
        return rol;
    }

    public void setRol(Rol rol) {
        this.rol = rol;
    }

    public void asignarArticulo(Cliente cliente, Articulo articulo) {
        cliente.setArticulo(articulo);
    }// Asigna un artículo a un cliente usando un setter de Cliente y usando de parámetro un articulo de Articulo

    public void retirarArticulo(Cliente cliente) {
        cliente.setArticulo(null);
    }// Retira el articulo asignado poniendo null en los parámetros

    @Override
    public String toString() {
        return "Administrador " + this.getNombreUsuario() + "(" + this.getId() + ")";
    }
}
