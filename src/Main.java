import articulos.AlbumMusica;
import articulos.Libro;
import articulos.Pelicula;
import articulos.Videojuego;
import usuarios.Administrador;
import usuarios.Cliente;

public class Main {
    public static void main(String[] args) {

        // Creación y prueba de libros
        Libro libro1 = new Libro("Kika Superbruja, Detective", 2005, 5, "Knister", 128, Libro.Genero.FANTASIA);
        System.out.println(libro1);
        System.out.println("Es largo: " + libro1.esLargo());
        Libro libro2 = new Libro("Frankenstein", 1818, 7.5, "Mary Shelley", 288, Libro.Genero.TERROR);
        System.out.println(libro2);
        System.out.println("Es largo: " + libro2.esLargo());

        // Creación y prueba de películas
        Pelicula pelicula1 = new Pelicula("Fantastic Mr. Fox", 2009, 3.75, "Wes Anderson", 88);
        System.out.println(pelicula1);
        pelicula1.getDuracionHorasYMinutos();
        System.out.println(pelicula1.getDuracionSegundos());
        Pelicula pelicula2 = new Pelicula("La Haine", 1995, 4.25, "Mathieu Kassovitz", 98);
        System.out.println(pelicula2);
        pelicula2.getDuracionHorasYMinutos();
        System.out.println(pelicula2.getDuracionSegundos());

        // Creación y prueba de álbumes de música
        AlbumMusica album1 = new AlbumMusica("Si abro los ojos no es real", 2025, 2.5, "Amaia", 12, false);
        System.out.println(album1);
        System.out.println(album1.getDuracionTotal(2.5));
        AlbumMusica album2 = new AlbumMusica("Runaway", 2010, 1.75, "Kanye West", 1, true);
        System.out.println(album2);

        // Creación y prueba de videojuegos
        Videojuego videojuego1 = new Videojuego("Hollow Knight", 2017, 4, "Team Cherry", "Nintendo Switch, Microsoft Windows", 7);
        System.out.println(videojuego1);
        System.out.println(videojuego1.paraAdultos());
        System.out.println(videojuego1.esApto(8));
        Videojuego videojuego2 = new Videojuego("Grand Theft Auto: San Andreas", 2004, 6, "Dan Houser, Navid Khonsari", "Microsoft Windows, PlayStation", 18);
        System.out.println(videojuego2);
        System.out.println(videojuego2.paraAdultos());
        System.out.println(videojuego2.esApto(17));

        // Creación y prueba de clientes
        Cliente cliente1 = new Cliente("terry1", "rtyhjhhhhmmvbnk", 24, 2001, videojuego1, 4);
        System.out.println(cliente1);
        System.out.println(cliente1.calcularPrecio(3,7));
        System.out.println(cliente1.esAdulto());
        System.out.println(cliente1.contrasenyaSegura());
        Cliente cliente2 = new Cliente("terryfeliz", "beyonce", 7, 2006, pelicula1, 10);
        System.out.println(cliente2);

        // Creación de administrador y prueba de sus funciones
        Administrador administrador1 = new Administrador("mimi", "111wsd/888psps", 1, 2000, Administrador.Rol.JEFE);
        System.out.println(administrador1);
        // El administrador asigna un nuevo artículo a un cliente
        administrador1.asignarArticulo(cliente2, pelicula2);
        System.out.println(cliente2.getArticulo());
        // El administrador retira el artículo de un cliente
        administrador1.retirarArticulo(cliente1);
        System.out.println(cliente1.getArticulo());
    }
}