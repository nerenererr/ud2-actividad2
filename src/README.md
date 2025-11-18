```markdown
# Actividad 2 UD2 - Sistema de Alquiler de Artículos
Sistema de gestión de alquiler de artículos multimedia implementado con programación orientada a objetos en Java.

## Descripción
Programa que implementa un sistema completo de alquiler con clases para diferentes tipos de artículos (libros, películas, álbumes de música y videojuegos) y usuarios (clientes y administradores). Utiliza herencia, polimorfismo y encapsulación.

## Estructura del proyecto
```
├── articulos/
│   ├── Articulo.java          # Clase base para todos los artículos
│   ├── Libro.java             # Gestión de libros
│   ├── Pelicula.java          # Gestión de películas
│   ├── AlbumMusica.java       # Gestión de álbumes musicales
│   └── Videojuego.java        # Gestión de videojuegos
├── usuarios/
│   ├── Usuario.java           # Clase base para usuarios
│   ├── Cliente.java           # Gestión de clientes
│   └── Administrador.java     # Gestión de administradores
└── Main.java                  # Clase principal de pruebas
```

## Funcionalidades principales

### Artículos
- **Libro**: Gestión de libros con autor, páginas y género. Incluye método para verificar si es largo (+200 páginas).
- **Película**: Gestión de películas con director y duración. Convierte duración a horas/minutos y segundos.
- **Álbum de Música**: Gestión de álbumes con autor y canciones. Calcula duración total del álbum.
- **Videojuego**: Gestión de videojuegos con director, plataformas y clasificación PEGI. Verifica si es apto por edad.

### Usuarios
- **Cliente**: Puede alquilar artículos y calcular el precio del alquiler.
- **Administrador**: Puede asignar y retirar artículos a clientes. Tiene roles (JEFE o VENDEDOR).

### Validaciones
- Verificación de mayoría de edad
- Validación de contraseñas seguras (mínimo 10 caracteres)
- Clasificación por edades en videojuegos (PEGI)

## Cómo ejecutar
1. Compilar:
```bash
javac Main.java
```
2. Ejecutar:
```bash
java Main
```

## Ejemplo de salida
```
[Libro] Kika Superbruja, Detective, de Knister (5.0 €/día)
Es largo: false
[Libro] Frankenstein, de Mary Shelley (7.5 €/día)
Es largo: true
[Película] Fantastic Mr. Fox, de Wes Anderson (3.75 €/día)
1 horas y 28 minutos
316800.0
[Álbum] Si abro los ojos no es real, de Amaia (2.5 €/día)
30.0
[Videojuego] Hollow Knight, de Team Cherry (4.0 €/día)
false
true
Cliente terry1 (24)
84.0
true
true
Administrador mimi(1)
[Película] La Haine, de Mathieu Kassovitz (4.25 €/día)
null
```

## Conceptos de POO utilizados
- **Herencia**: Clases derivadas de `Articulo` y `Usuario`
- **Encapsulación**: Atributos privados con getters y setters
- **Polimorfismo**: Sobrescritura del método `toString()`
- **Enumeraciones**: Para géneros literarios y roles de administrador

## Autor
[Nerea Ros Ocaña]
```