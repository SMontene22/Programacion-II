/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package casopractico02;

/**
 *
 * @author Sergio Montenegro
 */
import java.util.*;

public class CasoPractico02 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        Biblioteca biblioteca = new Biblioteca("Biblioteca Central");
        Map<String, Autor> autores = new HashMap<>();
        
        // Carga inicial para pruebas
        Autor autor1 = new Autor("A001", "Gabriel García Márquez", "Colombiana");
        Autor autor2 = new Autor("A002", "Jorge Luis Borges", "Argentina");
        Autor autor3 = new Autor("A003", "Isabel Allende", "Chilena");

        
        biblioteca.agregarLibro("ISBN001", "Cien años de soledad", 1967, autor1);
        biblioteca.agregarLibro("ISBN002", "El Aleph", 1949, autor2);
        biblioteca.agregarLibro("ISBN003", "La casa de los espíritus", 1982, autor3);
        biblioteca.agregarLibro("ISBN004", "Crónica de una muerte anunciada", 1981, autor1);
        biblioteca.agregarLibro("ISBN005", "Ficciones", 1944, autor2);


        int opcion;
        do {
            System.out.println("\nMenú de Biblioteca:");
            System.out.println("1. Crear autor");
            System.out.println("2. Agregar libro");
            System.out.println("3. Listar libros");
            System.out.println("4. Buscar libro por ISBN");
            System.out.println("5. Filtrar libros por año");
            System.out.println("6. Eliminar libro por ISBN");
            System.out.println("7. Mostrar cantidad total de libros");
            System.out.println("8. Mostrar autores disponibles");
            System.out.println("0. Salir");
            System.out.print("Seleccioná una opción: ");
            String entrada = sc.nextLine();
            try {
                opcion = Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                opcion = -1;
            }

            switch (opcion) {
                case 1: {
                    System.out.print("ID del autor: ");
                    String id = sc.nextLine();
                    System.out.print("Nombre del autor: ");
                    String nombre = sc.nextLine();
                    System.out.print("Nacionalidad: ");
                    String nacionalidad = sc.nextLine();
                    autores.put(id, new Autor(id, nombre, nacionalidad));
                    System.out.println("Autor creado.");

                    break;
                }
                case 2: {
                    System.out.print("ISBN del libro: ");
                    String isbn = sc.nextLine();
                    System.out.print("Título: ");
                    String titulo = sc.nextLine();
                    System.out.print("Año de publicación: ");
                    int anio = Integer.parseInt(sc.nextLine());
                    System.out.print("ID del autor: ");
                    String idAutor = sc.nextLine();
                    Autor autor = autores.get(idAutor);
                    if (autor != null) {
                        biblioteca.agregarLibro(isbn, titulo, anio, autor);
                        System.out.println("Libro agregado.");
                    } else {
                        System.out.println("Autor no encontrado.");
                    }

                    break;
                }
                case 3: {
                    System.out.println("Libros en la biblioteca:");
                    biblioteca.listarLibros();

                    break;
                }
                case 4: {
                    System.out.print("Ingresá el ISBN del libro: ");
                    String isbn = sc.nextLine();
                    Libro libro = biblioteca.buscarLibroPorIsbn(isbn);
                    if (libro != null) libro.mostrarInfo();
                    else System.out.println("Libro no encontrado.");
;
                    break;
                }
                case 5: {
                    System.out.print("Ingresá el año de publicación: ");
                    int anio = Integer.parseInt(sc.nextLine());
                    List<Libro> filtrados = biblioteca.filtrarLibrosPorAnio(anio);

                    if (filtrados.isEmpty()) {
                        System.out.println("No hay libros publicados en el año " + anio + ".");
                    } else {
                        System.out.println("Libros publicados en " + anio + ":");
                        filtrados.forEach(Libro::mostrarInfo);
                    }


                    break;

                }
                case 6: {
                    System.out.print("Ingresá el ISBN del libro a eliminar: ");
                    String isbn = sc.nextLine();
                    Libro libro = biblioteca.buscarLibroPorIsbn(isbn);
                    if (libro != null) {
                        biblioteca.eliminarLibro(isbn);
                        System.out.println("Libro eliminado.");
                    } else {
                        System.out.println("Libro no encontrado.");
                    }
                    biblioteca.listarLibros();
;
                    break;
                }
                case 7: {
                    System.out.println("Total de libros: " + biblioteca.obtenerCantidadLibros());

                    break;
                }
                case 8 :{
                    System.out.println("Autores disponibles:");
                    biblioteca.mostrarAutoresDisponibles();
                    break;
                }
                case 0: System.out.println("Saliendo...");break;
                default: System.out.println("Opción inválida.");
            }
            
            System.out.println("Presioná ENTER para continuar...");
            sc.nextLine();

        } while (opcion != 0);

    }
}

